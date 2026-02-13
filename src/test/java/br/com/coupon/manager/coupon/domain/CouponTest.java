package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CouponTest {

    @Test
    void constructor_acceptsValidFields() {
        CouponCode code = CouponCode.of("PROMO1");
        DiscountValue discountValue = DiscountValue.of(new BigDecimal("1.0"));
        ExpirationDate expirationDate = ExpirationDate.of(LocalDate.now().plusDays(1));
        Coupon coupon = new Coupon(code, "Desc", discountValue, expirationDate, false);
        assertThat(coupon.getDescription()).isEqualTo("Desc");
        assertThat(coupon.isPublished()).isFalse();
    }

    @Test
    void constructor_throwsWhenDescriptionNull() {
        CouponCode code = CouponCode.of("PROMO1");
        DiscountValue discountValue = DiscountValue.of(new BigDecimal("1.0"));
        ExpirationDate expirationDate = ExpirationDate.of(LocalDate.now().plusDays(1));
        assertThatThrownBy(() -> new Coupon(code, null, discountValue, expirationDate, false))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("Descrição");
    }

    @Test
    void constructor_throwsWhenDescriptionBlank() {
        CouponCode code = CouponCode.of("PROMO1");
        DiscountValue discountValue = DiscountValue.of(new BigDecimal("1.0"));
        ExpirationDate expirationDate = ExpirationDate.of(LocalDate.now().plusDays(1));
        assertThatThrownBy(() -> new Coupon(code, "   ", discountValue, expirationDate, false))
            .isInstanceOf(InvalidCouponException.class);
    }
}
