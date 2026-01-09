package com.challenge.api.tasks;

import com.challenge.api.utils.ApiConfig;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;


import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetSongDetails implements  Task {

    private final String songId;

    public GetSongDetails(String songId) {
        this.songId = songId;
    }

    public static Task withId(String songId) {
        return instrumented(GetSongDetails.class, songId);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/songs/v2/get-details?id=1217912247&l=en-US")
                        .with(request -> (RequestSpecification) request
                                .header("X-Rapidapi-Key", ApiConfig.API_KEY)
                                .header("X-Rapidapi-Host", ApiConfig.HOST)
                                .queryParam("id", songId)
                                .queryParam("l", "en-US")
                                .when()
                        )
        );
    }
}

