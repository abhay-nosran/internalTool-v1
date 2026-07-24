package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.Template.Field.GridCellTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridColumnTemplate;
import com.medineti.internalTool_v1.model.Template.Field.GridFieldTemplate;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class GridCellTemplateResponse {

    private Long id ;


    private String parentColumnId ;

    private int rowNum ;

    // it parent column isStatic then this value is valid
    private String value ;

    public  GridCellTemplateResponse(GridCellTemplate gridCellTemplate){

        this.setId(gridCellTemplate.getId());
        this.setValue(gridCellTemplate.getValue());
        this.setRowNum(gridCellTemplate.getRowNum());
        this.setParentColumnId(gridCellTemplate.getParentColumn().getColumnId());

    }

}
