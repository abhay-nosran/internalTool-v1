package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Submission.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormRepo extends JpaRepository<Form , Long> {

    @Query("SELECT f.id FROM Form f")
    List<Long> findAllFormIds();

}
