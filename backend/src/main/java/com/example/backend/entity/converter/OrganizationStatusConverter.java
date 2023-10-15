package com.example.backend.entity.converter;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

import org.springframework.util.StringUtils;

import com.example.backend.constant.OrganizationStatus;

@Converter
public class OrganizationStatusConverter implements AttributeConverter<OrganizationStatus, String> {

    @Override
    public String convertToDatabaseColumn(OrganizationStatus attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getCode();
    }

    @Override
    public OrganizationStatus convertToEntityAttribute(String dbData) {
        if (!StringUtils.hasLength(dbData)) {
            return null;
        }
        return OrganizationStatus.of(dbData);
    }
}
