package com.medineti.internalTool_v1.model.DTO.FormRetrieval;

public record UploadFileResponse (
        Long id ,
        String fileName ,
        String contentType ,
        Long size ,
        String storageKey
){
}
