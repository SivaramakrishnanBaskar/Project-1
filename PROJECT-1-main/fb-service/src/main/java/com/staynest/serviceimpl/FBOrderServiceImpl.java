package com.staynest.serviceimpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.staynest.config.BadRequestException;
import com.staynest.config.ResourceNotFoundException;
import com.staynest.dto.request.FBOrderRequestDto;
import com.staynest.dto.response.FBOrderResponseDto;
import com.staynest.entity.FBOrder;
import com.staynest.entity.MenuItem;
import com.staynest.enums.OrderStatus;
import com.staynest.repository.FBOrderRepository;
import com.staynest.repository.MenuItemRepository;
import com.staynest.service.FBOrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FBOrderServiceImpl implements FBOrderService {
    private static final Logger log = LoggerFactory.getLogger(FBOrderServiceImpl.class);

    private final FBOrderRepository fbOrderRepository;
    private final MenuItemRepository menuItemRepository;

    private FBOrderResponseDto toDto(FBOrder o) {
        return FBOrderResponseDto.builder()
                .orderId(o.getOrderId()).stayId(o.getStayId()).tableNumber(o.getTableNumber())
                .orderType(o.getOrderType()).itemsJson(o.getItemsJson()).totalAmount(o.getTotalAmount())
                .orderTime(o.getOrderTime()).status(o.getStatus()).build();
    }


    public FBOrderServiceImpl(FBOrderRepository fbOrderRepository, MenuItemRepository menuItemRepository) {
        this.fbOrderRepository = fbOrderRepository;
        this.menuItemRepository = menuItemRepository;
    }
    @Override
    @Transactional
    public FBOrderResponseDto placeOrder(FBOrderRequestDto dto) {
        log.info("Placing F&B order for stayId={}", dto.getStayId());
        double total = 0.0;
        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> items = mapper.readValue(dto.getItemsJson(), List.class);
            for (Map<String, Object> item : items) {
                Integer menuItemId = (Integer) item.get("menuItemId");
                Integer qty = (Integer) item.getOrDefault("quantity", 1);
                MenuItem menuItem = menuItemRepository.findById(menuItemId)
                        .orElseThrow(() -> new BadRequestException("MenuItem not found: " + menuItemId));
                total += menuItem.getPrice() * qty;
            }
        } catch (Exception e) {
            throw new BadRequestException("Invalid itemsJson format. Expected: [{\"menuItemId\":1,\"quantity\":2}]");
        }
        FBOrder order = FBOrder.builder().stayId(dto.getStayId()).tableNumber(dto.getTableNumber())
                .orderType(dto.getOrderType()).itemsJson(dto.getItemsJson())
                .totalAmount(total).status(OrderStatus.PLACED).build();
        return toDto(fbOrderRepository.save(order));
    }

    @Override
    public FBOrderResponseDto getOrderById(Integer id) {
        return toDto(fbOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FBOrder not found: " + id)));
    }

    @Override
    public List<FBOrderResponseDto> getOrdersByStay(Integer stayId) {
        return fbOrderRepository.findByStayId(stayId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public FBOrderResponseDto updateOrderStatus(Integer id, OrderStatus status) {
        FBOrder order = fbOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FBOrder not found: " + id));
        order.setStatus(status);
        return toDto(fbOrderRepository.save(order));
    }

    @Override
    public FBOrderResponseDto cancelOrder(Integer id) {
        FBOrder order = fbOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FBOrder not found: " + id));
        if (order.getStatus() != OrderStatus.PLACED)
            throw new BadRequestException("Cannot cancel order with status: " + order.getStatus());
        log.info("Cancelling orderId={}", id);
        order.setStatus(OrderStatus.CANCELLED);
        return toDto(fbOrderRepository.save(order));
    }
}
