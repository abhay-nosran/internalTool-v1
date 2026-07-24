package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.Template.Field.FileUploadFieldTemplate;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class FileUploadFieldTemplateResponse extends FieldTemplateResponse{

    private boolean multiple;

    private Integer maxFiles;

    private Integer maxFileSizeMb;

    private List<String> allowedExtensions ;

    @Override
    public FieldType getType() {
        return FieldType.FILE_UPLOAD;
    }

    public FileUploadFieldTemplateResponse(FileUploadFieldTemplate fileUploadFieldTemplate){
        super(fileUploadFieldTemplate) ;

        this.setMaxFiles(fileUploadFieldTemplate.getMaxFiles());
        this.setMultiple(fileUploadFieldTemplate.isMultiple());
        this.setMaxFileSizeMb(fileUploadFieldTemplate.getMaxFileSizeMb());

        this.setAllowedExtensions(fileUploadFieldTemplate.getAllowedExtensions());

    }
}
