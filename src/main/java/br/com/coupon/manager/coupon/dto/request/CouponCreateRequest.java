package br.com.coupon.manager.coupon.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Request para criação de cupom. Campos obrigatórios: code, description, discountValue, expirationDate.")
public record CouponCreateRequest(

    @NotNull(message = "Código é obrigatório")
    @Size(min = 1, message = "Código é obrigatório")
    @Schema(description = "Código alfanumérico do cupom (caracteres especiais serão removidos; tamanho final 6 caracteres)", example = "PROMO1")
    String code,

    @NotNull(message = "Descrição é obrigatória")
    @Size(min = 1, message = "Descrição é obrigatória")
    @Schema(description = "Descrição do cupom", example = "Desconto de 10%")
    String description,

    @NotNull(message = "Valor de desconto é obrigatório")
    @DecimalMin(value = "0.5", message = "Valor de desconto deve ser no mínimo 0,5")
    @Schema(description = "Valor do desconto (mínimo 0,5)", example = "10.00")
    BigDecimal discountValue,

    @NotNull(message = "Data de expiração é obrigatória")
    @Schema(description = "Data de expiração (não pode ser no passado)", example = "2026-12-31")
    LocalDate expirationDate,

    @Schema(description = "Se o cupom já está publicado", example = "false")
    boolean published
) {
}
