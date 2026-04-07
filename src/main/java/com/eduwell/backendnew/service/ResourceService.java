package com.eduwell.backendnew.service;

import com.eduwell.backendnew.entity.ResourceItem;
import com.eduwell.backendnew.repository.ResourceRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    public List<ResourceItem> getResources() {
        return resourceRepository.findAll();
    }
}
