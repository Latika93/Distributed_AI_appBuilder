package com.aiAppBuilder.workspace_service.workspace_service.dto.member;

import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role) {
}
