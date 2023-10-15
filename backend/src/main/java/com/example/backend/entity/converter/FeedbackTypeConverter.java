package com.example.backend.entity.converter;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

import org.springframework.util.StringUtils;

import com.example.backend.constant.FeedbackType;

@Converter
public class FeedbackTypeConverter implements AttributeConverter<FeedbackType, String> {

    @Override
    public String convertToDatabaseColumn(FeedbackType attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCode();
    }

    @Override
    public FeedbackType convertToEntityAttribute(String dbData) {
        if (!StringUtils.hasLength(dbData)) {
            return null;
        }
        return FeedbackType.of(dbData);
    }
}
