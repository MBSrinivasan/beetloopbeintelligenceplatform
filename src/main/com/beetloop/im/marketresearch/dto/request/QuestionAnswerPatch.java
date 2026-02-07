package com.beetloop.im.marketresearch.dto.request;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class QuestionAnswerPatch {

    private String questionId;
    private Object value;                  // text / number
    private List<String> selectedOptions;  // optionKey list
    private Map<String, Object> returnValues;
}

