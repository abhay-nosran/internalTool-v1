package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.*;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.SelectField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class SelectFieldTemplate extends FieldTemplate{

    @OneToMany(mappedBy = "parent")
    private List<FieldOption> options = new ArrayList<>();

    @Override
    public void setValues(FieldTemplateRequest fieldTemplateRequest){
        setBasicValues(fieldTemplateRequest);

        int displayOrder = 0 ;
        for(FieldOptionRequest fieldOptionRequest : fieldTemplateRequest.options()){

            FieldOption newFieldOption = this.createFieldOption(fieldOptionRequest , displayOrder++) ;
            newFieldOption.setParent(this);
            this.options.add(newFieldOption) ;
        }

    }

    private FieldOption createFieldOption(FieldOptionRequest fieldOptionRequest , int displayOrder){
        FieldOption fieldOption = new FieldOption() ;
        fieldOption.setDisplayOrder(displayOrder);
        fieldOption.setLabel(fieldOptionRequest.label());
        fieldOption.setValue(fieldOptionRequest.value());

        return fieldOption ;
    }

    @Override
    @Transient
    public FieldTemplateResponse getFieldTemplateResponse() {

        return createResponse(
                FieldType.SELECT,
                null,
                null,
                null,
                null,
                null,
                null,

                options.stream()
                        .map(option -> new FieldOptionResponse(
                                option.getId(),
                                option.getLabel(),
                                option.getValue()
                        ))
                        .toList(),

                null,
                null,
                null,
                null,
                this.getConditions()
        );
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