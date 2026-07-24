package com.medineti.internalTool_v1.controller;

import com.medineti.internalTool_v1.model.DTO.FileDownloadResponse;
import com.medineti.internalTool_v1.model.DTO.FormRetrieval.UploadFileResponse;
import com.medineti.internalTool_v1.model.Submission.UploadedFile;
import com.medineti.internalTool_v1.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api")
public class File {


    @Autowired
    FileService fileService ;

    // upload a file
    @PostMapping("/files/upload")
    public ResponseEntity<UploadFileResponse> uploadFile(@RequestParam("file") MultipartFile file){
        System.out.println("hitting file controller");
        UploadFileResponse response = fileService.uploadFile(file) ;
        return new ResponseEntity<>(response , HttpStatus.CREATED) ;
    }

    //  a file
    @GetMapping("/files/{id}/download")
    public ResponseEntity<FileDownloadResponse> downloadFile(@PathVariable Long id){

        // get the file with that id
        FileDownloadResponse response = fileService.downloadFle(id) ;

        return new ResponseEntity<>(response , HttpStatus.OK) ;

    }

    @GetMapping("/files/{id}")
    public ResponseEntity<?> getFile(@PathVariable Long id){

        try{
            UploadFileResponse response = fileService.getFile(id) ;
            return new ResponseEntity<>(response , HttpStatus.OK) ;
        }catch (Exception e){
            return new ResponseEntity<>("File with Id : " + id + " is not found", HttpStatus.BAD_REQUEST) ;
        }
    }

    @DeleteMapping("/files/{id}")
    public ResponseEntity<?> deleteFile(@PathVariable Long id){

        try{
            fileService.deleteFile(id) ;
            return new ResponseEntity<>("File with id : " + id + " deleted successfully" , HttpStatus.OK) ;
        }catch (Exception e){
            return new ResponseEntity<>("File with Id : " + id + " is not found", HttpStatus.BAD_REQUEST) ;
        }

    }

}
