package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;

public class Coupon {

    private final CouponCode code;
    private final String description;
    private final DiscountValue discountValue;
    private final ExpirationDate expirationDate;
    private final boolean published;

    public Coupon(CouponCode code, String description, DiscountValue discountValue,
                  ExpirationDate expirationDate, boolean published) {
        this.code = code;
        if (description == null || description.isBlank()) {
            throw new InvalidCouponException("Descrição do cupom é obrigatória.");
        }
        this.description = description.trim();
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.published = published;
    }

    public CouponCode getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public DiscountValue getDiscountValue() {
        return discountValue;
    }

    public ExpirationDate getExpirationDate() {
        return expirationDate;
    }

    public boolean isPublished() {
        return published;
    }
}
