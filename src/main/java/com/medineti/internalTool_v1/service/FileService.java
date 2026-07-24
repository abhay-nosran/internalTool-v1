package com.medineti.internalTool_v1.service;

import com.medineti.internalTool_v1.model.DTO.FileDownloadResponse;
import com.medineti.internalTool_v1.model.DTO.FormRetrieval.UploadFileResponse;
import com.medineti.internalTool_v1.model.Submission.UploadedFile;
import com.medineti.internalTool_v1.repo.UploadFileRepo;
import com.medineti.internalTool_v1.utils.CloudflareR2Client;
import com.medineti.internalTool_v1.utils.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.apache.tomcat.util.http.fileupload.FileUpload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.time.Duration;
import java.util.UUID;

@Data
@Service
public class FileService {

    @Autowired
    private CloudflareR2Client cloudflareR2Client ;

    @Autowired
    private UploadFileRepo uploadFileRepo;

    @Value("${s3.bucket.name}")
    private String bucketName ;

    public UploadFileResponse uploadFile(MultipartFile file){

        // create file object and upload it

        // id - not assigned , field is null , storageKey is not assigned
        UploadedFile uploadedFile = new UploadedFile(file) ;

        // create storage key
        String storageKey =
                "forms/"
                        + UUID.randomUUID()
                        + "-"
                        + file.getOriginalFilename();


        // upload this file
        cloudflareR2Client.putObject(bucketName , storageKey , file);

        uploadedFile.setStorageKey(storageKey);

        // save the upload file to db and get its id
        uploadedFile = uploadFileRepo.save(uploadedFile) ;

        return uploadedFile.getUploadFileResponse() ;

    }

    public FileDownloadResponse downloadFle(Long id) throws ResourceNotFoundException{

        // load the object
        UploadedFile uploadedFile = uploadFileRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("File not found")) ;

        // get the signed url
        String downloadUrl = cloudflareR2Client.generateDownloadUrl(bucketName ,uploadedFile.getStorageKey()) ;

        return new FileDownloadResponse(
                id ,
                uploadedFile.getFilename() ,
                downloadUrl
        ) ;

    }

    public UploadFileResponse getFile(Long id) throws ResourceNotFoundException{

        UploadedFile uploadedFile = uploadFileRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("No file is found with given id")) ;
        return  uploadedFile.getUploadFileResponse() ;
    }

    @Transactional
    public void deleteFile(Long id) throws ResourceNotFoundException{

        UploadedFile uploadedFile = uploadFileRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("File not found"));

        cloudflareR2Client.deleteObject(bucketName,uploadedFile.getStorageKey());

        uploadFileRepo.delete(uploadedFile);
    }

}
