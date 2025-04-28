package com.licence.project.handler;

import com.licence.project.Exception.ErrorCodes;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class CodeErrors {
    private int http;
    private ErrorCodes code;
    private String message;
    private List<String> errors = new ArrayList<>();


}
