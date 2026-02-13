package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DiscountValueTest {

    @Test
    void of_acceptsMinimumValue() {
        DiscountValue value = DiscountValue.of(new BigDecimal("0.5"));
        assertThat(value.getValue()).isEqualByComparingTo("0.5");
    }

    @Test
    void of_acceptsValueAboveMinimum() {
        DiscountValue value = DiscountValue.of(new BigDecimal("100.00"));
        assertThat(value.getValue()).isEqualByComparingTo("100.00");
    }

    @Test
    void of_throwsWhenNull() {
        assertThatThrownBy(() -> DiscountValue.of(null))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("obrigatório");
    }

    @Test
    void of_throwsWhenBelowMinimum() {
        assertThatThrownBy(() -> DiscountValue.of(new BigDecimal("0.4")))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("0,5");
    }

    @Test
    void of_throwsWhenZero() {
        assertThatThrownBy(() -> DiscountValue.of(BigDecimal.ZERO))
            .isInstanceOf(InvalidCouponException.class);
    }
}
