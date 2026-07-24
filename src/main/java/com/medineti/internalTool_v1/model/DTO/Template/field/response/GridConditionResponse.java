package com.medineti.internalTool_v1.model.DTO.Template.field.response;

import com.medineti.internalTool_v1.model.Template.Field.ConditionOperator;
import com.medineti.internalTool_v1.model.Template.Field.GridCondition;
import lombok.Data;

@Data

public class GridConditionResponse {

    private Long id ;

    private String sourceColumnId ;

    private String targetColumnId ;

    private ConditionOperator operator ;

    private String expectedValue ;

    public  GridConditionResponse(GridCondition gridCondition){

        this.setId(gridCondition.getId());
        this.setOperator(gridCondition.getOperator());
        this.setExpectedValue(gridCondition.getExpectedValue());

        this.setSourceColumnId(gridCondition.getSourceColumn().getColumnId());
        this.setTargetColumnId(gridCondition.getTargetColumn().getColumnId());

    }
}
