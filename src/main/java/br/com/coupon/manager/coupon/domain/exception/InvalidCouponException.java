package br.com.coupon.manager.coupon.domain.exception;

/**
 * Exceção para violações de regras de negócio do cupom (valor, data, código inválido).
 */
public class InvalidCouponException extends RuntimeException {

    public InvalidCouponException(String message) {
        super(message);
    }
}
