package br.com.coupon.manager.coupon.api;

import br.com.coupon.manager.coupon.application.CouponService;
import br.com.coupon.manager.coupon.dto.response.CouponResponse;
import br.com.coupon.manager.coupon.controller.CouponController;
import br.com.coupon.manager.coupon.domain.exception.CouponAlreadyDeletedException;
import br.com.coupon.manager.coupon.domain.exception.CouponNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CouponController.class)
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CouponService couponService;

    @Test
    void create_returns201WithBody() throws Exception {
        CouponResponse response = new CouponResponse(1L, "PROMO1", "Desc", new BigDecimal("10"), LocalDate.now().plusDays(1), false);
        when(couponService.create(any())).thenReturn(response);

        String body = """
            {"code":"PROMO-1!","description":"Desc","discountValue":10,"expirationDate":"2026-12-31","published":false}
            """;

        mockMvc.perform(post("/api/coupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.code").value("PROMO1"))
            .andExpect(jsonPath("$.description").value("Desc"));
    }

    @Test
    void create_returns400WhenDiscountValueBelowMinimum() throws Exception {
        String body = """
            {"code":"PROMO1","description":"Desc","discountValue":0.3,"expirationDate":"2026-12-31","published":false}
            """;

        mockMvc.perform(post("/api/coupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
            .andExpect(status().isBadRequest());
    }

    @Test
    void create_returns400WhenExpirationDateInPast() throws Exception {
        String body = """
            {"code":"PROMO1","description":"Desc","discountValue":1,"expirationDate":"2020-01-01","published":false}
            """;
        mockMvc.perform(post("/api/coupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
            .andExpect(status().isBadRequest());
        verify(couponService, never()).create(any());
    }

    @Test
    void getById_returns200WhenFound() throws Exception {
        CouponResponse response = new CouponResponse(1L, "PROMO1", "Desc", new BigDecimal("10"), LocalDate.now().plusDays(1), false);
        when(couponService.getById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/coupons/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.code").value("PROMO1"));
    }

    @Test
    void getById_returns404WhenNotFound() throws Exception {
        when(couponService.getById(999L)).thenThrow(new CouponNotFoundException(999L));

        mockMvc.perform(get("/api/coupons/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void delete_returns204WhenSuccess() throws Exception {
        doNothing().when(couponService).delete(1L);

        mockMvc.perform(delete("/api/coupons/1"))
            .andExpect(status().isNoContent());
        verify(couponService).delete(1L);
    }

    @Test
    void delete_returns404WhenNotFound() throws Exception {
        doThrow(new CouponNotFoundException(999L)).when(couponService).delete(999L);

        mockMvc.perform(delete("/api/coupons/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    void delete_returns409WhenAlreadyDeleted() throws Exception {
        doThrow(new CouponAlreadyDeletedException(1L)).when(couponService).delete(1L);

        mockMvc.perform(delete("/api/coupons/1"))
            .andExpect(status().isConflict());
    }
}
