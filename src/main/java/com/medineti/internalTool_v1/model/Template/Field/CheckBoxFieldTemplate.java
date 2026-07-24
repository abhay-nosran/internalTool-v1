package com.medineti.internalTool_v1.model.Template.Field;

import com.medineti.internalTool_v1.model.DTO.Submission.FieldRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.CheckBoxFieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldOptionRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.FieldType;
import com.medineti.internalTool_v1.model.DTO.Template.field.request.FieldTemplateRequest;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.CheckBoxFieldTemplateResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldOptionResponse;
import com.medineti.internalTool_v1.model.DTO.Template.field.response.FieldTemplateResponse;
import com.medineti.internalTool_v1.model.Submission.CheckBoxField;
import com.medineti.internalTool_v1.model.Submission.Field;
import com.medineti.internalTool_v1.model.Submission.SelectedOption;
import com.medineti.internalTool_v1.utils.InvalidFieldDataException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.JsonNode;


import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class CheckBoxFieldTemplate extends FieldTemplate {

    @OneToMany(
            mappedBy = "parent",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<FieldOption> options ;

    public CheckBoxFieldTemplate(CheckBoxFieldTemplateRequest request){

        List<FieldOption> newOptions = new ArrayList<>();

        // set the basic values
        super(request) ;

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

    public FieldTemplateResponse toResponse(){
        return new CheckBoxFieldTemplateResponse(this) ;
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
