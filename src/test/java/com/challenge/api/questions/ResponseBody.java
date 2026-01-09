package com.challenge.api.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class ResponseBody {

    public static Question<String> asString() {
        return actor -> SerenityRest.lastResponse().asString();
    }
}
