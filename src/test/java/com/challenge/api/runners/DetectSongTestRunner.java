package com.challenge.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        glue = "com.challenge.api.stepdefinitions",
        features = "src/test/resources/features/detectSong.feature",
        tags = "@FUNBACK",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {"pretty"}
)
public class DetectSongTestRunner {
}