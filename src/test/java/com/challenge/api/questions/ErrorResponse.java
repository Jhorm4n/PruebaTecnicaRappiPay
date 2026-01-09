package com.challenge.api.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;
import java.util.Map;

public class ErrorResponse implements Question<Boolean> {

    private final String expectedTitle;
    private final String expectedStatus;
    private final String expectedCode;

    public ErrorResponse(String expectedTitle, String expectedStatus, String expectedCode) {
        this.expectedTitle = expectedTitle;
        this.expectedStatus = expectedStatus;
        this.expectedCode = expectedCode;
    }

    public static ErrorResponse matches(String title, String status, String code) {
        return new ErrorResponse(title, status, code);
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        List<Map<String, Object>> errors =
                SerenityRest.lastResponse().jsonPath().getList("errors");

        if (errors == null || errors.isEmpty()) {
            return false;
        }

        Map<String, Object> error = errors.get(0);

        return expectedTitle.equals(error.get("title"))
                && expectedStatus.equals(error.get("status"))
                && expectedCode.equals(error.get("code"))
                && error.get("id") != null
                && error.get("detail") != null;
    }
}

