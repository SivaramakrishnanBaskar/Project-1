package com.staynest.repository;

import com.staynest.entity.FolioItem;
import com.staynest.enums.ChargeType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FolioItemRepository extends JpaRepository<FolioItem, Integer> {
    List<FolioItem> findByStayRecord_StayId(Integer stayId);
    List<FolioItem> findByChargeType(ChargeType chargeType);
}
