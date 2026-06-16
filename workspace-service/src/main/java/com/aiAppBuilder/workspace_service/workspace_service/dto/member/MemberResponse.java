package com.aiAppBuilder.workspace_service.workspace_service.dto.member;

import com.aiAppBuilder.common_lib.common_lib.enums.ProjectRole;
import java.time.Instant;

public record MemberResponse(
        Long userId,
        String username,
        String name,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
