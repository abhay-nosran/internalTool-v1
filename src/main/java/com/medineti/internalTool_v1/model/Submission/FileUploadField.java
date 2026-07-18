package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import com.medineti.internalTool_v1.model.DTO.FormRetrieval.UploadFileResponse;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileUploadField extends Field {

    @OneToMany(
            mappedBy = "field" ,
            cascade = CascadeType.ALL ,
            orphanRemoval = true
    )
    private List<UploadedFile> uploadFiles = new ArrayList<>();

    @Transient
    public FieldResponse getFieldResponse(){

        List<UploadFileResponse> responses = new ArrayList<>( );
        for (UploadedFile uploadedFile : this.getUploadFiles()){
            responses.add(uploadedFile.getUploadFileResponse()) ;
        }
        return new FieldResponse(this.getId() , this.getTemplate().getId() , responses) ;
    }
}
