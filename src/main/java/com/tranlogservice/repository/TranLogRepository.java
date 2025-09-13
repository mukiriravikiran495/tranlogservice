package com.tranlogservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tranlogservice.entity.TranLog;

@Repository
public interface TranLogRepository extends JpaRepository<TranLog, Long>{

}
