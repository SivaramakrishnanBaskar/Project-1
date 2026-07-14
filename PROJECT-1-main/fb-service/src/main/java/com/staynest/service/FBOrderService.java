package com.staynest.service;

import com.staynest.dto.request.FBOrderRequestDto;
import com.staynest.dto.response.FBOrderResponseDto;
import com.staynest.enums.OrderStatus;
import java.util.List;

public interface FBOrderService {
    FBOrderResponseDto placeOrder(FBOrderRequestDto dto);
    FBOrderResponseDto getOrderById(Integer id);
    List<FBOrderResponseDto> getOrdersByStay(Integer stayId);
    FBOrderResponseDto updateOrderStatus(Integer id, OrderStatus status);
    FBOrderResponseDto cancelOrder(Integer id);
}
