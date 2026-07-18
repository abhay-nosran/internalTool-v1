package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import com.medineti.internalTool_v1.model.Template.FieldOption;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckBoxField extends Field {

    @OneToMany(
            mappedBy = "field",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
   private List<SelectedOption> selectedOptions = new ArrayList<>();

    @Transient
    public FieldResponse getFieldResponse(){
        List<Long> fieldOptionIds = new ArrayList<>() ;
        // get the FieldOptionId for each selected Option
        for(SelectedOption selectedOption : this.getSelectedOptions()){
            fieldOptionIds.add(selectedOption.getOption().getId()) ;
        }
        return new FieldResponse(this.getId() , this.getTemplate().getId() , fieldOptionIds) ;
    }

}
