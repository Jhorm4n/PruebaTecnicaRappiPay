package com.challenge.api.stepdefinitions;

import com.challenge.api.abilities.CallAnApiAbility;
import com.challenge.api.questions.AlbumNameQuestion;
import com.challenge.api.questions.ErrorResponse;
import com.challenge.api.questions.ResponseStatus;
import com.challenge.api.tasks.GetSongDetails;
import com.challenge.api.utils.ApiConfig;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;


import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class GetSongsStepDefinitions {

    private Actor actor;

    @Before
    public void setUp() {
        actor = Actor.named("Jhorman");
    }

    @Given("que tengo acceso a la API de Shazam")
    public void queTengoAccesoALaApi() {
        actor.can(CallAnApiAbility.at(ApiConfig.BASE_URL));
    }

    @When("quiero solicitar la información de la canción con {string}")
    public void quieroSolicitarLaInformacionDeLaCancionCon(String songId) {
        actor.attemptsTo(GetSongDetails.withId(songId));
    }

    @Then("la respuesta debe tener el código de estado {int}")
    public void laRespuestaDebeTenerElCodigoDeEstado(int codigoEsperado) {
        assertThat(actor.asksFor(ResponseStatus.code()), equalTo(codigoEsperado));
    }

    @And("la respuesta debe incluir el título de la canción {string}")
    public void laRespuestaDebeIncluirElTituloDeLaCancion(String tituloCancion) {
        assertThat(actor.asksFor(AlbumNameQuestion.value()), equalTo(tituloCancion));
    }

    @And("la respuesta debe incluir el título de la respuesta {string} con el código {string} y estado {string}")
    public void laRespuestaDebeIncluirElTituloDeLaRespuestaYElCodigoYEstado(String tituloRespuesta, String code, String status) {
        assertThat(actor.asksFor(ErrorResponse.matches(tituloRespuesta,status,code)), equalTo(true));
    }


}

