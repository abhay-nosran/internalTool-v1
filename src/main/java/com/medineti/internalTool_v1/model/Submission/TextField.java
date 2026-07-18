package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TextField extends Field {

    private String value;

    @Transient
    public FieldResponse getFieldResponse(){
        return new FieldResponse(this.getId() , this.getTemplate().getId() , this.getValue()) ;
    }
}
