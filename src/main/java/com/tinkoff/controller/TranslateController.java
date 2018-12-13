package com.tinkoff.controller;

import com.tinkoff.feign.TranslateFeign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/")
public class TranslateController {

    @Value("${feign.key}")
    private String KEY;

    private final TranslateFeign translateFeign;

    @Autowired
    public TranslateController(TranslateFeign translateFeign) {
        this.translateFeign = translateFeign;
    }

    @RequestMapping(value = "/translate", method = RequestMethod.GET)
    public String getTranslate(@RequestParam("text") String text, @RequestParam("from") String from,
                               @RequestParam("to") String to) {

        return translateFeign.getTranslate(KEY, from + "-" + to, text);
    }
}
