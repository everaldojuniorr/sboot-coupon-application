package br.com.coupon.manager.coupon.controller;

import br.com.coupon.manager.coupon.application.CouponService;
import br.com.coupon.manager.coupon.dto.request.CouponCreateRequest;
import br.com.coupon.manager.coupon.dto.response.CouponResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Cupons", description = "API de gestão de cupons")
@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @Operation(summary = "Criar cupom", description = "Campos obrigatórios: code, description, discountValue, expirationDate. Código é normalizado para 6 caracteres alfanuméricos. Valor mínimo 0,5. Data de expiração não pode ser no passado.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Cupom criado", content = @Content(schema = @Schema(implementation = CouponResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou regra de negócio violada")
    })
    @PostMapping
    public ResponseEntity<CouponResponse> create(@Valid @RequestBody CouponCreateRequest request) {
        CouponResponse response = couponService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Buscar cupom por ID", description = "Retorna 200 com o cupom ou 404 se não existir ou estiver deletado.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "OK", content = @Content(schema = @Schema(implementation = CouponResponse.class))),
        @ApiResponse(responseCode = "404", description = "Cupom não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CouponResponse> getById(@PathVariable Long id) {
        CouponResponse response = couponService.getById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Deletar cupom", description = "Soft delete. Não é possível deletar um cupom já deletado (retorna 409).")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Cupom deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Cupom não encontrado"),
        @ApiResponse(responseCode = "409", description = "Cupom já foi deletado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        couponService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
