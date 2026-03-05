package com.order_service.interfaces.rest;

import com.order_service.interfaces.rest.dto.ApiResponse;
import com.order_service.interfaces.rest.dto.OrderRequest;
import com.order_service.interfaces.rest.dto.OrderResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/order")
public class OrderController {

        private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
        private static final String SERVICE_NAME = "order-service";

        @PostMapping
        public ResponseEntity<ApiResponse<OrderResponse>> createOrder(
                        @RequestBody @Valid OrderRequest request,
                        HttpServletRequest httpRequest) {
                String incomingTraceId = httpRequest.getHeader("X-Trace-Id");
                String traceId = (incomingTraceId == null || incomingTraceId.isBlank())
                                ? UUID.randomUUID().toString()
                                : incomingTraceId;
                Instant now = Instant.now();
                String path = httpRequest.getRequestURI();

                // Demo nghiệp vụ: tính tổng tiền và sinh orderId
                BigDecimal totalAmount = request.getUnitPrice()
                                .multiply(BigDecimal.valueOf(request.getQuantity()));
                UUID orderId = UUID.randomUUID();

                logger.info(
                                "Create order traceId={} productCode={} quantity={} totalAmount={}",
                                traceId,
                                request.getProductCode(),
                                request.getQuantity(),
                                totalAmount);

                OrderResponse orderResponse = new OrderResponse(
                                orderId,
                                request.getProductCode(),
                                request.getQuantity(),
                                totalAmount,
                                "CREATED",
                                now);

                ApiResponse<OrderResponse> response = new ApiResponse<>(
                                SERVICE_NAME,
                                path,
                                traceId,
                                now,
                                orderResponse);

                return ResponseEntity.status(HttpStatus.CREATED)
                                .header("X-Trace-Id", traceId)
                                .body(response);
        }
}
