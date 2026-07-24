package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Template.Field.FieldTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FieldTemplateRepo extends JpaRepository<FieldTemplate , Long> {


}
