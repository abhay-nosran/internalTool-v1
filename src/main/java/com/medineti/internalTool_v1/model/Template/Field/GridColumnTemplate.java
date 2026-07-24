package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.GridColumnTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.GridColumnTemplateResponse;
import com.medineti.internalTool_v1.utils.FieldTemplateFactory;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
public class GridColumnTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    // to be set by parentGrid
    private int displayOrder ;

    // given by frontend to map column and conditions
    private String columnId ;

    private String columnHeading ;

    // if column is static its cells will have a valid value to be displayed
    private boolean isStatic ;

    // null if column is static
    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JoinColumn(name = "field_template_id")
    private FieldTemplate field;

    // set by parent
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_grid_id")
    private GridFieldTemplate parentGrid ;


    public GridColumnTemplate(GridColumnTemplateRequest request) {

        this.setColumnId(request.columnId());
        this.setColumnHeading(request.columnHeading());
        this.setStatic(request.isStatic());

        if(!(this.isStatic())) this.setField(FieldTemplateFactory.generateFieldTemplate(request.field()));
    }

    public GridColumnTemplateResponse toResponse(){
        return new GridColumnTemplateResponse(this) ;
    }
}
