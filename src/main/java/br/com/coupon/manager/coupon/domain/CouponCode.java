package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;

import java.util.regex.Pattern;


public record CouponCode(String value) {

    private static final int CODE_LENGTH = 6;
    private static final Pattern ALPHANUMERIC = Pattern.compile("[^a-zA-Z0-9]");

    public static CouponCode of(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidCouponException("Código do cupom é obrigatório.");
        }
        String normalized = ALPHANUMERIC.matcher(raw).replaceAll("");
        if (normalized.length() < CODE_LENGTH) {
            throw new InvalidCouponException(
                "Código do cupom deve ter pelo menos 6 caracteres alfanuméricos após remoção de caracteres especiais. Valor recebido: " + raw);
        }
        String code = normalized.length() > CODE_LENGTH ? normalized.substring(0, CODE_LENGTH) : normalized;
        return new CouponCode(code);
    }

    public String getValue() {
        return value;
    }
}
