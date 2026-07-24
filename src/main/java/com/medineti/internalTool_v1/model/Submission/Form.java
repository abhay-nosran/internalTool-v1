package com.medineti.internalTool_v1.model.Submission;

import com.medineti.internalTool_v1.model.Template.Form.FormTemplate;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Form {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private FormTemplate template;

    private FormStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime submittedAt;

    @OneToMany(
            mappedBy = "form" ,
            cascade = CascadeType.ALL ,
            orphanRemoval = true
    )
    private List<Field> fields = new ArrayList<>();
}
