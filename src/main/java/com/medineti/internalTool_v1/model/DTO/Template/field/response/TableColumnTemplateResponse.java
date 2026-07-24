package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.Template.Field.TableColumnTemplate;

import lombok.Data;

@Data
public class TableColumnTemplateResponse {

    private Long id ;
    private int displayOrder ;
    private FieldTemplateResponse field ;

    public TableColumnTemplateResponse(TableColumnTemplate tableColumnTemplate){

        this.setId(tableColumnTemplate.getId());
        this.setDisplayOrder(tableColumnTemplate.getDisplayOrder());
        this.setField(tableColumnTemplate.getField().toResponse());

    }
}
