package com.eduwell.backendnew.repository;

import com.eduwell.backendnew.entity.ResourceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<ResourceItem, Long> {
}
