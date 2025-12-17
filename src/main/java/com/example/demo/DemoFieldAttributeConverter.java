package com.example.demo;

import jakarta.persistence.AttributeConverter;

public class DemoFieldAttributeConverter implements AttributeConverter<DemoField, String> {
    @Override
    public String convertToDatabaseColumn(DemoField demoField) {
        return demoField.value();
    }

    @Override
    public DemoField convertToEntityAttribute(String s) {
        return new DemoField(s);
    }
}
