package com.aiAppBuilder.workspace_service.workspace_service.service;

import com.aiAppBuilder.workspace_service.workspace_service.dto.project.DeployResponse;
import org.jspecify.annotations.Nullable;

public interface DeploymentService {
    @Nullable
    DeployResponse deploy(Long projectId);
}
