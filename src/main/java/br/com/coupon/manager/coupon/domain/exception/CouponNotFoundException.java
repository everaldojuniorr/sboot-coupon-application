package br.com.coupon.manager.coupon.domain.exception;

public class CouponNotFoundException extends RuntimeException {

    public CouponNotFoundException(Long id) {
        super("Cupom não encontrado com id: " + id);
    }
}
