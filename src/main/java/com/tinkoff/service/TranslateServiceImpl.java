package com.tinkoff.service;

import com.tinkoff.dto.RequestDto;
import com.tinkoff.dto.ResponseDto;
import com.tinkoff.feign.TranslateFeign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TranslateServiceImpl implements TranslateService {

    @Value("${feign.key}")
    private String KEY;

    private final TranslateFeign translateFeign;

    @Autowired
    public TranslateServiceImpl(TranslateFeign translateFeign) {
        this.translateFeign = translateFeign;
    }

    @Override
    public ResponseDto getTranslate(RequestDto requestDto) {
        return translateFeign.getTranslate(KEY, requestDto.getFrom() + "-" + requestDto.getTo(), requestDto.getText());
    }
}
