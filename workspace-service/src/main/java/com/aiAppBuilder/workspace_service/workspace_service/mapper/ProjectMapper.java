package com.aiAppBuilder.workspace_service.workspace_service.mapper;

import com.aiAppBuilder.workspace_service.workspace_service.dto.project.ProjectResponse;
import com.aiAppBuilder.workspace_service.workspace_service.dto.project.ProjectSummaryResponse;
import com.aiAppBuilder.workspace_service.workspace_service.entity.Project;
import org.mapstruct.Mapper;
import com.aiAppBuilder.common_lib.common_lib.enums.ProjectRole;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project, ProjectRole role);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);

}