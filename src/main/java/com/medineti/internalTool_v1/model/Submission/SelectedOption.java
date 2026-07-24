package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.Template.Field.FieldOption;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SelectedOption {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private CheckBoxField field;

    @ManyToOne(fetch = FetchType.LAZY)
    private FieldOption option;
}
