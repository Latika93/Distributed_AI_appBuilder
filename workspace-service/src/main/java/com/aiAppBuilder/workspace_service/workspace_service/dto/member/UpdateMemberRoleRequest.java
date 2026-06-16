package com.aiAppBuilder.workspace_service.workspace_service.dto.member;

import com.aiAppBuilder.common_lib.common_lib.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role) {
}
