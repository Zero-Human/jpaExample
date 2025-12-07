package com.example.demo.Converter;

import com.example.demo.common.Crypto;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public class CryptoConverter implements AttributeConverter<String, String> {
    @Override
    public String convertToDatabaseColumn(String text) {
        return Crypto.encrypt(text);
    }

    @Override
    public String convertToEntityAttribute(String text) {
        return Crypto.decrypt(text);
    }
}
