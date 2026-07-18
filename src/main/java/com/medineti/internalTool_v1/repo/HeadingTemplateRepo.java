package com.medineti.internalTool_v1.repo;

import com.medineti.internalTool_v1.model.Template.HeadingTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HeadingTemplateRepo extends JpaRepository<HeadingTemplate , Long> {


        @Query("""
            SELECT h
            FROM HeadingTemplate h
            WHERE h.formTemplate.formId = :formId
              AND h.parent IS NULL
            ORDER BY h.displayOrder
            """)
        List<HeadingTemplate> findRootHeadingsByFormId(@Param("formId") String formId);

}
