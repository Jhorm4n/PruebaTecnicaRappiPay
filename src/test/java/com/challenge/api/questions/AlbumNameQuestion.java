package com.challenge.api.questions;

import com.challenge.api.models.DataResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class AlbumNameQuestion {
    public static Question<String> value() {
        return actor -> {
            String json = SerenityRest.lastResponse().asString();
            ObjectMapper mapper = new ObjectMapper();
            DataResponse response = null;
            try {
                response = mapper.readValue(json, DataResponse.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            return response.getData().get(0).getAttributes().getAlbumName();
        };
    }
}