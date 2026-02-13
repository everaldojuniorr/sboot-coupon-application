package br.com.coupon.manager.coupon.application;

import br.com.coupon.manager.coupon.domain.Coupon;
import br.com.coupon.manager.coupon.domain.exception.CouponAlreadyDeletedException;
import br.com.coupon.manager.coupon.domain.exception.CouponNotFoundException;
import br.com.coupon.manager.coupon.dto.request.CouponCreateRequest;
import br.com.coupon.manager.coupon.dto.response.CouponResponse;
import br.com.coupon.manager.coupon.persistence.CouponEntity;
import br.com.coupon.manager.coupon.persistence.CouponRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Transactional
    public CouponResponse create(CouponCreateRequest request) {
        Coupon coupon = CouponMapper.toDomain(request);
        CouponEntity entity = CouponMapper.toEntity(coupon);
        entity = couponRepository.save(entity);
        return CouponMapper.toResponse(entity);
    }

    @Transactional(readOnly = true)
    public CouponResponse getById(Long id) {
        CouponEntity entity = couponRepository.findByIdAndDeletedAtIsNull(id)
            .orElseThrow(() -> new CouponNotFoundException(id));
        return CouponMapper.toResponse(entity);
    }

    @Transactional
    public void delete(Long id) {
        CouponEntity entity = couponRepository.findById(id)
            .orElseThrow(() -> new CouponNotFoundException(id));
        if (entity.getDeletedAt() != null) {
            throw new CouponAlreadyDeletedException(id);
        }
        entity.setDeletedAt(Instant.now());
        couponRepository.save(entity);
    }
}
