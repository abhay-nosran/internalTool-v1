package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.*;
import com.medineti.internalTool_v1.model.Submission.CheckBoxField;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.SelectedOption;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;
import tools.jackson.databind.JsonNode;


import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class CheckBoxFieldTemplate extends FieldTemplate {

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

    @Transient
    public FieldTemplateResponse getFieldTemplateResponse() {

        return createResponse(
                FieldType.CHECKBOX,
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

        if (!request.value().isArray()) {
            throw new InvalidFieldDataException("Expected an array of option ids.");
        }

        CheckBoxField field = new CheckBoxField();
        field.setTemplate(this);

        for (JsonNode node : request.value()) {

            if (!node.isIntegralNumber()) {
                throw new InvalidFieldDataException("Invalid option id.");
            }

            Long optionId = node.asLong();

            boolean found = false;

            for (FieldOption option : this.getOptions()) {

                if (option.getId().equals(optionId)) {

                    SelectedOption selectedOption = new SelectedOption();
                    selectedOption.setField(field);
                    selectedOption.setOption(option);

                    field.getSelectedOptions().add(selectedOption);

                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new InvalidFieldDataException(
                        "Invalid option id: " + optionId
                );
            }
        }

        return field;
    }
}
