package com.example.backend.entity.converter;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

import org.springframework.context.annotation.Bean;
import org.springframework.util.StringUtils;

import com.example.backend.constant.ParticipationStatus;

@Converter
public class ParticipationStatusConverter implements AttributeConverter<ParticipationStatus, String> {

    @Override
    public String convertToDatabaseColumn(ParticipationStatus attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCode();
    }

    @Override
    public ParticipationStatus convertToEntityAttribute(String dbData) {
        if (!StringUtils.hasLength(dbData)) {
            return null;
        }
        return ParticipationStatus.of(dbData);
    }
}
