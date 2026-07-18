package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.*;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.RadioField;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;



@Entity
@Data
public class RadioFieldTemplate extends FieldTemplate{

    @OneToMany(
            mappedBy = "parent",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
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
                FieldType.RADIO,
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

        RadioField field = new RadioField();

        field.setTemplate(this);
        field.setSelectedOption(option);

        return field;
    }
}