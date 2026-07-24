package com.medineti.internalTool_v1.model.DTO;

public record FileDownloadResponse(
        Long id,
        String fileName,
        String downloadUrl
) {}
