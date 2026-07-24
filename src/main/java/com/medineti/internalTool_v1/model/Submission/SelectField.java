package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import com.medineti.internalTool_v1.model.Template.Field.FieldOption;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SelectField extends Field {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "selected_option_id")
    private FieldOption selectedOption;

    @Transient
    public FieldResponse getFieldResponse(){
        return new FieldResponse(this.getId() , this.getTemplate().getId() , this.getSelectedOption().getId()) ;
    }
}
