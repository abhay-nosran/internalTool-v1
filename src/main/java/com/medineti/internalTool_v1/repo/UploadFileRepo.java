package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Submission.UploadedFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UploadFileRepo extends JpaRepository<UploadedFile , Long> {
}
