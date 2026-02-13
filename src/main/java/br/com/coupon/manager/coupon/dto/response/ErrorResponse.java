package br.com.coupon.manager.coupon.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Resposta padronizada de erro da API")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
    @Schema(description = "Mensagem de erro") String message,
    @Schema(description = "Path do request") String path,
    @Schema(description = "Timestamp do erro") Instant timestamp,
    @Schema(description = "Código HTTP") Integer status
) {
}
