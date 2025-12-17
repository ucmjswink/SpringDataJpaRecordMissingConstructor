package com.example.demo;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DemoEntity {

    public DemoEntity() {
    }

    public DemoEntity(DemoField field) {
        this.field = field;
    }

    @Id
    long id;

    @Convert(converter = DemoFieldAttributeConverter.class)
    DemoField field;
}
