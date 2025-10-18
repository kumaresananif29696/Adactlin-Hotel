package org.sample;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Administrator\\eclipse-workspace\\AdactinHotelCucumberProject\\src\\test\\resources\\Features", glue = "org.stepdef", 
dryRun = false, strict = false, monochrome = false)

public class TestRunner {

}
