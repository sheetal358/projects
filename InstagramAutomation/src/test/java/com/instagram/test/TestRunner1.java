package com.instagram.test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//testng
@CucumberOptions(features = "src/test/resources/com.instagram.feature",
glue = {"com.instagram.stepdefinition" },
monochrome = true, strict = true)

public class TestRunner1 extends AbstractTestNGCucumberTests {
}
