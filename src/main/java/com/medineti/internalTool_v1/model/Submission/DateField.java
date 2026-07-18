package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.DTO.FormRetrieval.FieldResponse;
import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DateField extends Field{

    private LocalDate value ;

    @Transient
    public FieldResponse getFieldResponse(){
        return new FieldResponse(this.getId() , this.getTemplate().getId() , this.getValue()) ;
    }
}
