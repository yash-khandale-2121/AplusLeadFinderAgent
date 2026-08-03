package com.aplus.leadhunter.repository;

import com.aplus.leadhunter.domain.entity.Notification;
import com.aplus.leadhunter.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserOrderByCreatedAtDesc(User user);
}
