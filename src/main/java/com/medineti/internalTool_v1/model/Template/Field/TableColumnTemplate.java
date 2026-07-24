package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.TableColumnRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.TableColumnTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.utils.FieldTemplateFactory;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@NoArgsConstructor
public class TableColumnTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // always set by the parent
    private int displayOrder;

    @OneToOne(cascade = CascadeType.ALL)
    private FieldTemplate field;

    // always set by parent
    @ManyToOne(fetch = FetchType.LAZY)
    private TableFieldTemplate tableField;

    public TableColumnTemplate(TableColumnRequest request){

        FieldTemplate newFieldTemplate = FieldTemplateFactory.generateFieldTemplate(request.field()) ;
        this.setField(newFieldTemplate);

    }

    public TableColumnTemplateResponse toResponse(){

        return new TableColumnTemplateResponse(this) ;
    }
}