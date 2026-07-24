package com.medineti.internalTool_v1.model.Template.Field;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TableRowTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    String rowLabel;

    int displayOrder;

    @ManyToOne
    private TableFieldTemplate tableField ;

}
