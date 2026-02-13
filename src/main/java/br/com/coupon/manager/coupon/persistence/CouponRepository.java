package br.com.coupon.manager.coupon.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CouponRepository extends JpaRepository<CouponEntity, Long> {

    Optional<CouponEntity> findByIdAndDeletedAtIsNull(Long id);
}
