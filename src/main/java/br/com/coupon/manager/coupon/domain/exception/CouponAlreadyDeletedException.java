package br.com.coupon.manager.coupon.domain.exception;

public class CouponAlreadyDeletedException extends RuntimeException {

    public CouponAlreadyDeletedException(Long id) {
        super("Cupom já foi deletado. Id: " + id);
    }
}
