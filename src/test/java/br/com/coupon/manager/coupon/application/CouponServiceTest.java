package br.com.coupon.manager.coupon.application;

import br.com.coupon.manager.coupon.domain.CouponCode;
import br.com.coupon.manager.coupon.domain.DiscountValue;
import br.com.coupon.manager.coupon.domain.ExpirationDate;
import br.com.coupon.manager.coupon.domain.exception.CouponAlreadyDeletedException;
import br.com.coupon.manager.coupon.domain.exception.CouponNotFoundException;
import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import br.com.coupon.manager.coupon.dto.request.CouponCreateRequest;
import br.com.coupon.manager.coupon.dto.response.CouponResponse;
import br.com.coupon.manager.coupon.persistence.CouponEntity;
import br.com.coupon.manager.coupon.persistence.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponService couponService;

    @Test
    void create_normalizesCodeAndReturnsResponse() {
        CouponCreateRequest request = new CouponCreateRequest(
            "PROMO-1!",
            "Desc",
            new BigDecimal("1.0"),
            LocalDate.now().plusDays(1),
            true
        );

        CouponEntity saved = new CouponEntity();
        saved.setId(1L);
        saved.setCode("PROMO1");
        saved.setDescription("Desc");
        saved.setDiscountValue(new BigDecimal("1.0"));
        saved.setExpirationDate(LocalDate.now().plusDays(1));
        saved.setPublished(true);
        when(couponRepository.save(any(CouponEntity.class))).thenReturn(saved);

        CouponResponse response = couponService.create(request);

        assertThat(response.code()).isEqualTo("PROMO1");
        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.published()).isTrue();
        verify(couponRepository).save(any(CouponEntity.class));
    }

    @Test
    void create_throwsWhenDiscountValueInvalid() {
        CouponCode code = CouponCode.of("PROMO1");
        assertThatThrownBy(() -> DiscountValue.of(new BigDecimal("0.4")))
            .isInstanceOf(InvalidCouponException.class);
    }

    @Test
    void create_throwsWhenExpirationDateInPast() {
        Clock clock = Clock.fixed(Instant.parse("2025-06-01T12:00:00Z"), ZoneId.systemDefault());
        assertThatThrownBy(() -> ExpirationDate.of(LocalDate.of(2025, 1, 1), clock))
            .isInstanceOf(InvalidCouponException.class);
    }

    @Test
    void getById_returnsResponseWhenFound() {
        CouponEntity entity = new CouponEntity();
        entity.setId(1L);
        entity.setCode("PROMO1");
        entity.setDescription("Desc");
        entity.setDiscountValue(new BigDecimal("10"));
        entity.setExpirationDate(LocalDate.now().plusDays(1));
        entity.setPublished(false);
        when(couponRepository.findByIdAndDeletedAtIsNull(1L)).thenReturn(Optional.of(entity));

        CouponResponse response = couponService.getById(1L);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.code()).isEqualTo("PROMO1");
    }

    @Test
    void getById_throwsWhenNotFound() {
        when(couponRepository.findByIdAndDeletedAtIsNull(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> couponService.getById(999L))
            .isInstanceOf(CouponNotFoundException.class)
            .hasMessageContaining("999");
    }

    @Test
    void delete_setsDeletedAtWhenActive() {
        CouponEntity entity = new CouponEntity();
        entity.setId(1L);
        entity.setCode("PROMO1");
        entity.setDescription("Desc");
        entity.setDiscountValue(new BigDecimal("10"));
        entity.setExpirationDate(LocalDate.now().plusDays(1));
        entity.setPublished(false);
        when(couponRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(couponRepository.save(any(CouponEntity.class))).thenAnswer(i -> i.getArgument(0));

        couponService.delete(1L);

        verify(couponRepository).save(argThat(e -> e.getDeletedAt() != null));
    }

    @Test
    void delete_throwsWhenNotFound() {
        when(couponRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> couponService.delete(999L))
            .isInstanceOf(CouponNotFoundException.class);
    }

    @Test
    void delete_throwsWhenAlreadyDeleted() {
        CouponEntity entity = new CouponEntity();
        entity.setId(1L);
        entity.setDeletedAt(Instant.now());
        when(couponRepository.findById(1L)).thenReturn(Optional.of(entity));

        assertThatThrownBy(() -> couponService.delete(1L))
            .isInstanceOf(CouponAlreadyDeletedException.class)
            .hasMessageContaining("1");
        verify(couponRepository, never()).save(any());
    }
}
