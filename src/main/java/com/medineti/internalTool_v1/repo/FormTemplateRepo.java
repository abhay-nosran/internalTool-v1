package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Template.Form.FormTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormTemplateRepo extends JpaRepository<FormTemplate , Long> {

    @Query("SELECT f FROM FormTemplate f WHERE f.formId = :formId")
    Optional<FormTemplate> findByFormId(@Param("formId") String formId);

    @Query("SELECT f FROM FormTemplate f")
    List<FormTemplate> findAllTemplates();

    Optional<FormTemplate> findTopByFormIdOrderByVersionDesc(String formId);

}
