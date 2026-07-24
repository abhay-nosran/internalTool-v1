package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FileUploadFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FileUploadFieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.FileUploadField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class FileUploadFieldTemplate extends FieldTemplate {

    private boolean multiple;

    private Integer maxFiles;

    /**
     * Maximum size of each file in MB.
     */
    private Integer maxFileSizeMb;

    @ElementCollection
    private List<String> allowedExtensions = new ArrayList<>();

    public FileUploadFieldTemplate(FileUploadFieldTemplateRequest request){

        super(request);
        this.multiple = request.multiple();
        this.maxFiles = request.maxFiles();
        this.maxFileSizeMb = request.maxFileSizeMb();
        this.allowedExtensions = new ArrayList<>(request.allowedExtensions());

    }

    public FieldTemplateResponse toResponse(){
        return new FileUploadFieldTemplateResponse(this) ;
    }

    @Override
    public Field createField(FieldRequest request) {

        if (!request.value().isArray()) {
            throw new InvalidFieldDataException(
                    "Expected uploaded file ids."
            );
        }

        if (!isMultiple() && request.value().size() > 1) {
            throw new InvalidFieldDataException(
                    "Only one file is allowed."
            );
        }

        if (getMaxFiles() != null &&
                request.value().size() > getMaxFiles()) {

            throw new InvalidFieldDataException(
                    "Maximum number of files exceeded."
            );
        }

        FileUploadField field = new FileUploadField();

        field.setTemplate(this);

        for (JsonNode node : request.value()) {

            Long uploadedFileId = node.asLong();
            // as of now all give uploadedFileId are already uploaded
//            UploadedFile file =
//                    uploadedFileRepository.findById(uploadedFileId)
//                            .orElseThrow(() ->
//                                    new InvalidFieldDataException(
//                                            "Uploaded file not found."
//                                    ));
//
//            field.getFiles().add(file);
        }

        return field;
    }
}
