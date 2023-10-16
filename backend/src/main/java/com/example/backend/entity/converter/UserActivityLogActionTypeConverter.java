package com.example.backend.entity.converter;

import com.example.backend.constant.FeedbackType;
import com.example.backend.constant.UserActivityLogActionType;
import org.springframework.util.StringUtils;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class UserActivityLogActionTypeConverter implements AttributeConverter<UserActivityLogActionType,String> {
    @Override
    public String convertToDatabaseColumn(UserActivityLogActionType userActivityLogActionType) {
        if (userActivityLogActionType == null) {
            return null;
        }
        return userActivityLogActionType.getCode();
    }

    @Override
    public UserActivityLogActionType convertToEntityAttribute(String s) {
        if (!StringUtils.hasLength(s)) {
            return null;
        }
        return UserActivityLogActionType.of(s);
    }
}
