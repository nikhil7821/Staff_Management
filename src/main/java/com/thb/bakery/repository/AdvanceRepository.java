package com.thb.bakery.repository;

import com.thb.bakery.entity.AdvanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdvanceRepository extends JpaRepository<AdvanceEntity, Long> {
    @Modifying
    @Query("DELETE FROM AdvanceEntity a WHERE a.staff.staffid = :staffId")
    void deleteByStaffId(@Param("staffId") Long staffId);
}

