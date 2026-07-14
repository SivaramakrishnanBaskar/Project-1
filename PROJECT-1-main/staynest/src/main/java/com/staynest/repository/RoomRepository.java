package com.staynest.repository;

import com.staynest.entity.Room;
import com.staynest.enums.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByStatus(RoomStatus status);
    List<Room> findByRoomType_RoomTypeId(Integer roomTypeId);
    List<Room> findByFloor(Integer floor);
}
