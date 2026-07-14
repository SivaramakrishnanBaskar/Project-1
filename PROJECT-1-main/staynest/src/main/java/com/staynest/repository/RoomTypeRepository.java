package com.staynest.repository;

import com.staynest.entity.RoomType;
import com.staynest.enums.RoomTypeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomTypeRepository extends JpaRepository<RoomType, Integer> {
    List<RoomType> findByStatus(RoomTypeStatus status);
}
