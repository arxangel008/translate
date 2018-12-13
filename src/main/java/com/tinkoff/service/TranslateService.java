package com.tinkoff.service;

import com.tinkoff.dto.RequestDto;
import com.tinkoff.dto.ResponseDto;

public interface TranslateService {

    ResponseDto getTranslate(RequestDto requestDto);
}
