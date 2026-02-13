package br.com.coupon.manager.coupon.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Resposta do cupom (código já normalizado em 6 caracteres alfanuméricos)")
public record CouponResponse(
    @Schema(description = "Identificador do cupom") Long id,
    @Schema(description = "Código normalizado (6 caracteres)") String code,
    @Schema(description = "Descrição") String description,
    @Schema(description = "Valor do desconto") BigDecimal discountValue,
    @Schema(description = "Data de expiração") LocalDate expirationDate,
    @Schema(description = "Se está publicado") boolean published
) {
}
