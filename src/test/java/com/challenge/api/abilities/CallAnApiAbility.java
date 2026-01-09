package com.challenge.api.abilities;

import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

public class CallAnApiAbility {

    public static Ability at(String baseUrl) {
        return CallAnApi.at(baseUrl);
    }
}

