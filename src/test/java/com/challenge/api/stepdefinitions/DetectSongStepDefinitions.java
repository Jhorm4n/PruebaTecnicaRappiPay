package com.challenge.api.stepdefinitions;

import com.challenge.api.abilities.CallAnApiAbility;
import com.challenge.api.tasks.DetectSong;
import com.challenge.api.utils.ApiConfig;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;

public class DetectSongStepDefinitions {

    private Actor actor;

    @Before
    public void setUp() {
        actor = Actor.named("Jhorman").whoCan(CallAnApiAbility.at(ApiConfig.BASE_URL)
        );
    }

    @When("envío un payload de texto plano para detectar una canción")
    public void envioUnPayloadDeTextoPlano() {

        String payload = "1234";

        actor.attemptsTo(
                DetectSong.withPayload(payload)
        );
    }

    @Then("la respuesta debe contener información de la canción detectada")
    public void validarRespuesta() {
        String songTitle =
                SerenityRest.lastResponse()
                        .jsonPath()
                        .getString("track.title");

        assertThat("El título de la canción no debería ser null", songTitle, notNullValue());
    }
}

