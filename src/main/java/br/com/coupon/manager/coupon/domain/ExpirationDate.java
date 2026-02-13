package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;

import java.time.Clock;
import java.time.LocalDate;

public record ExpirationDate(LocalDate value) {

    public static ExpirationDate of(LocalDate date) {
        return of(date, Clock.systemDefaultZone());
    }

    public static ExpirationDate of(LocalDate date, Clock clock) {
        if (date == null) {
            throw new InvalidCouponException("Data de expiração é obrigatória.");
        }
        LocalDate today = LocalDate.now(clock);
        if (date.isBefore(today)) {
            throw new InvalidCouponException(
                "Data de expiração não pode ser no passado. Data recebida: " + date);
        }
        return new ExpirationDate(date);
    }

    public LocalDate getValue() {
        return value;
    }
}
