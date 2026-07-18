package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Template.FormTemplateResponse;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormTemplate {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    Long id ;

    @Column
    private String formId ;
    private String name ;
    private String description ;
    private Integer version ;
    private boolean active ;

    @OneToMany(
            mappedBy = "formTemplate",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<HeadingTemplate> headings = new ArrayList<>();

    private FormTemplateResponse getFormTemplateResponse(){

        // headings of this contain all headings but we are only interested in the headings whose parent is null
        // either we can travese the headings and get the nulls
        // get the nulls from the database and use them and wrap them into a formTemplateResponse
        return null ;

    }

}
