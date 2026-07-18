package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Submission.Form;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormRepo extends JpaRepository<Form , Long> {
}
