package com.medineti.internalTool_v1.model.Template;

import com.medineti.internalTool_v1.model.Submission.SelectedOption;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FieldOption {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String label;

    private String value;

    private Integer displayOrder;

    @ManyToOne
    @JoinColumn(name = "parent_field_id")
    private FieldTemplate parent ;


}

