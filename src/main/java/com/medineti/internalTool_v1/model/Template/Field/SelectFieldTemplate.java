package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldOptionRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.SelectFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldOptionResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.SelectFieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.SelectField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class SelectFieldTemplate extends FieldTemplate{

    @OneToMany(mappedBy = "parent")
    private List<FieldOption> options = new ArrayList<>();


    public SelectFieldTemplate(SelectFieldTemplateRequest request){

        super(request);

        List<FieldOption> newOptions = new ArrayList<>();

        int displayOrder = 0 ;
        for(FieldOptionRequest fieldOptionRequest : request.options()){
            FieldOption newFieldOption = this.createFieldOption(fieldOptionRequest , displayOrder++) ;
            newFieldOption.setParent(this);
            newOptions.add(newFieldOption) ;
        }

        this.setOptions(newOptions);

    }

    private FieldOption createFieldOption(FieldOptionRequest fieldOptionRequest , int displayOrder){
        FieldOption fieldOption = new FieldOption() ;
        fieldOption.setDisplayOrder(displayOrder);
        fieldOption.setLabel(fieldOptionRequest.label());
        fieldOption.setValue(fieldOptionRequest.value());

        return fieldOption ;
    }

    @Override
    public FieldTemplateResponse toResponse() {
        return new SelectFieldTemplateResponse(this);
    }

    @Override
    public Field createField(FieldRequest request) {

        if (!request.value().isIntegralNumber()) {
            throw new InvalidFieldDataException("Invalid option selected.");
        }

        Long optionId = request.value().asLong();

        FieldOption option = getOptions()
                .stream()
                .filter(o -> o.getId().equals(optionId))
                .findFirst()
                .orElseThrow(() ->
                        new InvalidFieldDataException("Invalid option selected.")
                );

        SelectField field = new SelectField();

        field.setTemplate(this);
        field.setSelectedOption(option);

        return field;
    }
}