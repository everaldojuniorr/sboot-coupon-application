package br.com.coupon.manager.coupon.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CouponRepositoryTest {

    @Autowired
    private CouponRepository couponRepository;

    @Test
    void findByIdAndDeletedAtIsNull_returnsEntityWhenNotDeleted() {
        CouponEntity entity = new CouponEntity();
        entity.setCode("PROMO1");
        entity.setDescription("Test");
        entity.setDiscountValue(new BigDecimal("10"));
        entity.setExpirationDate(LocalDate.now().plusDays(1));
        entity.setPublished(false);
        entity = couponRepository.save(entity);

        assertThat(couponRepository.findByIdAndDeletedAtIsNull(entity.getId())).isPresent();
    }

    @Test
    void findByIdAndDeletedAtIsNull_returnsEmptyWhenDeleted() {
        CouponEntity entity = new CouponEntity();
        entity.setCode("PROMO2");
        entity.setDescription("Test");
        entity.setDiscountValue(new BigDecimal("10"));
        entity.setExpirationDate(LocalDate.now().plusDays(1));
        entity.setPublished(false);
        entity = couponRepository.save(entity);
        entity.setDeletedAt(Instant.now());
        couponRepository.save(entity);

        assertThat(couponRepository.findByIdAndDeletedAtIsNull(entity.getId())).isEmpty();
    }

    @Test
    void findById_returnsEntityEvenWhenDeleted() {
        CouponEntity entity = new CouponEntity();
        entity.setCode("PROMO3");
        entity.setDescription("Test");
        entity.setDiscountValue(new BigDecimal("10"));
        entity.setExpirationDate(LocalDate.now().plusDays(1));
        entity.setPublished(false);
        entity = couponRepository.save(entity);
        entity.setDeletedAt(Instant.now());
        couponRepository.save(entity);

        assertThat(couponRepository.findById(entity.getId())).isPresent();
        assertThat(couponRepository.findById(entity.getId()).orElseThrow().getDeletedAt()).isNotNull();
    }
}
