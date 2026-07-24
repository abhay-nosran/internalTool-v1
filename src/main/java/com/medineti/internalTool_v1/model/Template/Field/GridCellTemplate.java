package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Template.field.request.GridCellTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.GridCellTemplateResponse;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class GridCellTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    // to be set by parent grid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_grid_id")
    private GridFieldTemplate parentGrid ;

    // to be set by parent grid
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_column_id")
    private GridColumnTemplate parentColumn ;

    private int rowNum ;

    // it parent column isStatic then this value is valid
    private String value ;

    public GridCellTemplate(GridCellTemplateRequest request) {
        this.setValue(request.value());
        this.setRowNum(request.rowNum());
    }

    public GridCellTemplateResponse toResponse(){
        return new GridCellTemplateResponse(this) ;
    }
}
