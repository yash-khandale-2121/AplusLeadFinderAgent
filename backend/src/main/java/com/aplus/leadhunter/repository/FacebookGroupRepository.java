package com.aplus.leadhunter.repository;

import com.aplus.leadhunter.domain.entity.FacebookGroup;
import com.aplus.leadhunter.domain.enums.GroupStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacebookGroupRepository extends JpaRepository<FacebookGroup, Long> {
    List<FacebookGroup> findByStatus(GroupStatus status);
}
