package com.aiAppBuilder.workspace_service.workspace_service.mapper;

import com.aiAppBuilder.common_lib.common_lib.dto.FileNode;
import com.aiAppBuilder.workspace_service.workspace_service.entity.ProjectFile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectFileMapper {

    List<FileNode> toListOfFileNode(List<ProjectFile> projectFileList);
}
