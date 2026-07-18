package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Template.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.HeadingTemplateResponse;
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
public class HeadingTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String headingId;

    private String name;

    private String description;

    @Enumerated(EnumType.STRING)
    private HeadingType type; // {Tab , Normal}

    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_template_id")
    private FormTemplate formTemplate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_heading_id")
    private HeadingTemplate parent;

    @OneToMany(
            mappedBy = "parent",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<HeadingTemplate> headings = new ArrayList<>();

    @OneToMany(
            mappedBy = "heading",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<FieldTemplate> fields = new ArrayList<>();

    public HeadingTemplateResponse getHeadingTemplateResponse(){

        // get heading responses and field Responses

        // headings
        List<HeadingTemplateResponse> headings = new ArrayList<>() ;
        for(HeadingTemplate heading : this.headings){
            headings.add(heading.getHeadingTemplateResponse());
        }

        // fields
        List<FieldTemplateResponse> fields = new ArrayList<>();
        for(FieldTemplate field : this.fields){
            fields.add(field.getFieldTemplateResponse()) ;
        }

        // create a HeadingTemplateResponse
        return new HeadingTemplateResponse(
                this.id ,
                this.headingId ,
                this.name ,
                this.description ,
                this.type ,
                this.displayOrder ,
                headings ,
                fields
        );
    }
}
