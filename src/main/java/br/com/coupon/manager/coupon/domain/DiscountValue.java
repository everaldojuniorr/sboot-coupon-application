package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;

import java.math.BigDecimal;

public record DiscountValue(BigDecimal value) {

    private static final BigDecimal MINIMUM = new BigDecimal("0.5");

    public static DiscountValue of(BigDecimal value) {
        if (value == null) {
            throw new InvalidCouponException("Valor de desconto é obrigatório.");
        }
        if (value.compareTo(MINIMUM) < 0) {
            throw new InvalidCouponException(
                "Valor de desconto deve ser no mínimo 0,5. Valor recebido: " + value);
        }
        return new DiscountValue(value);
    }

    public BigDecimal getValue() {
        return value;
    }
}
