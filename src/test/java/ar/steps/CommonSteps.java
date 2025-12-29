package ar.steps;

import api.config.EntityConfiguration;
import com.crowdar.api.rest.APIManager;
import com.crowdar.core.PageSteps;

import org.apache.commons.lang.StringUtils;
import io.cucumber.java.en.*;
import com.google.api.client.repackaged.com.google.common.base.Splitter;
// ... otras importaciones ...
import org.testng.Assert;
import services.Services;
import api.config.EntityConfiguration;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;

public class CommonSteps extends PageSteps {

    @When("I perform a '(.*)' to '(.*)' endpoint with the '(.*)' and '(.*)'$")
    public void doRequest(String methodName, String entity, String jsonName, String jsonReplacementValues) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
        Class entityService= EntityConfiguration.valueOf(entity).getEntityService();
        Map<String, String> parameters = getParameters(jsonReplacementValues);
        String jsonPath= "request/".concat(jsonName);
        if(parameters ==null)
            {
                entityService.getMethod(methodName.toLowerCase(), String.class).invoke("", jsonPath);
            }
        else
            {
                entityService.getMethod(methodName.toLowerCase(), String.class, Map.class).invoke("", jsonPath, parameters);
            }
    }


    private Map<String, String> getParameters(String jsonReplacementValues) {
        Map<String, String> parameters = null;
        if (!StringUtils.isEmpty(jsonReplacementValues)) {
            parameters = Splitter.on(",").withKeyValueSeparator(":").split(jsonReplacementValues);
        }
        return parameters;
    }

    @Then("status code (.*)$ is obtained" )
    public void iWillGetTheProperStatusCodeStatusCode(int expStatusCode)
    {
        int actualStatusCode=APIManager.getLastResponse().getStatusCode();
        Assert.assertEquals(actualStatusCode,expStatusCode,"Status code are not equals");

    }


} // <--- Única llave de cierre de la clase