package com.staynest.repository;

import com.staynest.entity.FBOrder;
import com.staynest.enums.OrderStatus;
import com.staynest.enums.OrderType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FBOrderRepository extends JpaRepository<FBOrder, Integer> {
    List<FBOrder> findByStayId(Integer stayId);
    List<FBOrder> findByStatus(OrderStatus status);
    List<FBOrder> findByOrderType(OrderType orderType);
}
