package br.com.coupon.manager.coupon.application;

import br.com.coupon.manager.coupon.domain.Coupon;
import br.com.coupon.manager.coupon.domain.CouponCode;
import br.com.coupon.manager.coupon.domain.DiscountValue;
import br.com.coupon.manager.coupon.domain.ExpirationDate;
import br.com.coupon.manager.coupon.dto.request.CouponCreateRequest;
import br.com.coupon.manager.coupon.dto.response.CouponResponse;
import br.com.coupon.manager.coupon.persistence.CouponEntity;

public final class CouponMapper {

    private CouponMapper() {
    }

    public static Coupon toDomain(CouponCreateRequest request) {
        CouponCode code = CouponCode.of(request.code());
        DiscountValue discountValue = DiscountValue.of(request.discountValue());
        ExpirationDate expirationDate = ExpirationDate.of(request.expirationDate());
        return new Coupon(code, request.description(), discountValue, expirationDate, request.published());
    }

    public static CouponEntity toEntity(Coupon coupon) {
        CouponEntity entity = new CouponEntity();
        entity.setCode(coupon.getCode().getValue());
        entity.setDescription(coupon.getDescription());
        entity.setDiscountValue(coupon.getDiscountValue().getValue());
        entity.setExpirationDate(coupon.getExpirationDate().getValue());
        entity.setPublished(coupon.isPublished());
        return entity;
    }

    public static CouponResponse toResponse(CouponEntity entity) {
        return new CouponResponse(
            entity.getId(),
            entity.getCode(),
            entity.getDescription(),
            entity.getDiscountValue(),
            entity.getExpirationDate(),
            entity.isPublished()
        );
    }
}
