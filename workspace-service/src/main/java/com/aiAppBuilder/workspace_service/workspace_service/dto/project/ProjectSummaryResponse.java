package com.aiAppBuilder.workspace_service.workspace_service.dto.project;
import com.aiAppBuilder.common_lib.common_lib.enums.ProjectRole;
import java.time.Instant;

public record ProjectSummaryResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        ProjectRole role
) {
}