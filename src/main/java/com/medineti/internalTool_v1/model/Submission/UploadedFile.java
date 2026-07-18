package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.UploadFileResponse;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UploadedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @ManyToOne(fetch = FetchType.LAZY)
    private FileUploadField field ;

    private String filename ;

    private String storageKey ;

    private String contentType ;

    private Long size ;

    public UploadFileResponse getUploadFileResponse(){
        return new UploadFileResponse(this.getId() , this.getFilename() , this.getContentType() , this.getSize()) ;
    }
}
