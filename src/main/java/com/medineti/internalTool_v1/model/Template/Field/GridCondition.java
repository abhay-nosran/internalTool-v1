package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.GridConditionRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.GridConditionResponse;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class GridCondition {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    // to be set by parent grid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_grid_id")
    private GridFieldTemplate parentGrid ;

    // source column value is check to enable the targe column (this has to be implemented cell wise by the frontend)
    // to be set by parentGrid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_column_id")
    private GridColumnTemplate sourceColumn ;

    // to be set by parent grid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_column_id")
    private GridColumnTemplate targetColumn ;

    @Enumerated(EnumType.STRING)
    private ConditionOperator operator ;

    private String expectedValue ;

    public GridCondition(GridConditionRequest request) {

        this.setOperator(request.operator());
        this.setExpectedValue(request.expectedValue());

    }

    public GridConditionResponse toResponse(){
        return new GridConditionResponse(this) ;
    }
}
