package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.Template.Field.FieldTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridColumnTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridFieldTemplate;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class GridColumnTemplateResponse {

    private Long id ;

    private int displayOrder ;

    private String columnId ;

    private String columnHeading ;

    private boolean isStatic ;

    private FieldTemplateResponse field;


    public GridColumnTemplateResponse(GridColumnTemplate gridColumnTemplate){

        this.setId(gridColumnTemplate.getId());
        this.setDisplayOrder(gridColumnTemplate.getDisplayOrder());
        this.setColumnId(gridColumnTemplate.getColumnId());
        this.setColumnHeading(gridColumnTemplate.getColumnHeading());
        this.setStatic(gridColumnTemplate.isStatic());
        if(!(gridColumnTemplate.isStatic())) this.setField(gridColumnTemplate.getField().toResponse());

    }
}
