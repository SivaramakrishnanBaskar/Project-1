package com.staynest.controller;

import com.staynest.dto.request.FBOrderRequestDto;
import com.staynest.dto.response.FBOrderResponseDto;
import com.staynest.enums.OrderStatus;
import com.staynest.service.FBOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fb-orders")
public class FBOrderController {

    private final FBOrderService fbOrderService;

    @PostMapping
    public ResponseEntity<FBOrderResponseDto> place(@RequestBody FBOrderRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fbOrderService.placeOrder(dto));
    }

    @GetMapping
    public ResponseEntity<List<FBOrderResponseDto>> getByStay(@RequestParam Integer stayId) {
        return ResponseEntity.ok(fbOrderService.getOrdersByStay(stayId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FBOrderResponseDto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(fbOrderService.getOrderById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<FBOrderResponseDto> updateStatus(@PathVariable Integer id,
                                                            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(fbOrderService.updateOrderStatus(id, status));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<FBOrderResponseDto> cancel(@PathVariable Integer id) {
        return ResponseEntity.ok(fbOrderService.cancelOrder(id));
    }

    public FBOrderController(FBOrderService fbOrderService) {
        this.fbOrderService = fbOrderService;
    }
}
