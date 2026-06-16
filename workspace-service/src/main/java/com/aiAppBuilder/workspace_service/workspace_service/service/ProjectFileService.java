package com.aiAppBuilder.workspace_service.workspace_service.service;


import com.aiAppBuilder.common_lib.common_lib.dto.FileTreeDto;
import com.aiAppBuilder.workspace_service.workspace_service.dto.project.FileContentResponse;

public interface ProjectFileService {
    FileTreeDto getFileTree(Long projectId);

    String getFileContent(Long projectId, String path);

    void saveFile(Long projectId, String filePath, String fileContent);
}
