package com.aplus.leadhunter.repository;

import com.aplus.leadhunter.domain.entity.MonitoringSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonitoringSessionRepository extends JpaRepository<MonitoringSession, Long> {
}
