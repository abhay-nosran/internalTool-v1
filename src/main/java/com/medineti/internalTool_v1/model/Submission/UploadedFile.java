package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.UploadFileResponse;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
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
        return new UploadFileResponse(this.getId() , this.getFilename() , this.getContentType() , this.getSize() , this.getStorageKey()) ;
    }

    public UploadedFile(MultipartFile file){

        this.setFilename(file.getName());
        this.setSize(file.getSize());
        this.setContentType(file.getContentType());

    }
}
