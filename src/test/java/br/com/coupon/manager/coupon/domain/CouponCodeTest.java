package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CouponCodeTest {

    @Test
    void of_removesSpecialCharacters_andTruncatesToSix() {
        CouponCode code = CouponCode.of("PROMO-1!");
        assertThat(code.getValue()).isEqualTo("PROMO1");
    }

    @Test
    void of_keepsExactlySixWhenInputHasSixAlphanumeric() {
        CouponCode code = CouponCode.of("ABC123");
        assertThat(code.getValue()).isEqualTo("ABC123");
    }

    @Test
    void of_truncatesWhenMoreThanSixAlphanumeric() {
        CouponCode code = CouponCode.of("ABCDEF12");
        assertThat(code.getValue()).isEqualTo("ABCDEF");
    }

    @Test
    void of_throwsWhenNull() {
        assertThatThrownBy(() -> CouponCode.of(null))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("obrigatório");
    }

    @Test
    void of_throwsWhenBlank() {
        assertThatThrownBy(() -> CouponCode.of("   "))
            .isInstanceOf(InvalidCouponException.class);
    }

    @Test
    void of_throwsWhenLessThanSixAlphanumericAfterNormalization() {
        assertThatThrownBy(() -> CouponCode.of("AB!@#"))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("6 caracteres");
    }
}
