package com.aplus.leadhunter.repository;

import com.aplus.leadhunter.domain.entity.RawPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawPostRepository extends JpaRepository<RawPost, Long> {
    boolean existsByPostHash(String postHash);
}
