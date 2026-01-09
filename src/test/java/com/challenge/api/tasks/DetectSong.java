package com.challenge.api.tasks;

import com.challenge.api.utils.ApiConfig;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DetectSong implements Task {

    private final String payload;

    public DetectSong(String payload) {
        this.payload = payload;
    }

    public static DetectSong withPayload(String payload) {
        return instrumented(DetectSong.class, payload);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Post.to("/songs/detect")
                        .with(request -> request
                                .header("x-rapidapi-key",ApiConfig.API_KEY)
                                .header("x-rapidapi-host", ApiConfig.HOST)
                                .header("Content-Type", "text/plain")
                                .body(payload)
                        )
        );
    }
}


