package br.com.coupon.manager.coupon.domain;

import br.com.coupon.manager.coupon.domain.exception.InvalidCouponException;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExpirationDateTest {

    @Test
    void of_acceptsFutureDate() {
        Clock clock = Clock.fixed(Instant.parse("2025-01-01T12:00:00Z"), ZoneId.systemDefault());
        ExpirationDate date = ExpirationDate.of(LocalDate.of(2025, 12, 31), clock);
        assertThat(date.getValue()).isEqualTo(LocalDate.of(2025, 12, 31));
    }

    @Test
    void of_acceptsToday() {
        LocalDate today = LocalDate.now();
        ExpirationDate date = ExpirationDate.of(today);
        assertThat(date.getValue()).isEqualTo(today);
    }

    @Test
    void of_throwsWhenNull() {
        assertThatThrownBy(() -> ExpirationDate.of(null))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("obrigatória");
    }

    @Test
    void of_throwsWhenPast() {
        Clock clock = Clock.fixed(Instant.parse("2025-06-01T12:00:00Z"), ZoneId.systemDefault());
        assertThatThrownBy(() -> ExpirationDate.of(LocalDate.of(2025, 1, 1), clock))
            .isInstanceOf(InvalidCouponException.class)
            .hasMessageContaining("passado");
    }
}
