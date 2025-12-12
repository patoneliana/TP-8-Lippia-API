package ar.steps;

import api.config.EntityConfiguration;
import api.model.Data;
import com.crowdar.api.rest.APIManager;
import com.crowdar.core.PageSteps;
import org.apache.commons.lang.StringUtils;
import io.cucumber.java.en.*;
import com.google.api.client.repackaged.com.google.common.base.Splitter;
// ... otras importaciones ...
import services.Servicios;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

public class CommonSteps extends PageSteps {

    @When("^I perform a '(.*)' to '(.*)' endpoint with the '(.*)' and '(.*)'$")
    public void doRequest(String methodName, String entity, String jsonName, String jsonReplacementValues) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
        // ... contenido del método ...
    }

    private Map<String, String> getParameters(String jsonReplacementValues) {
        Map<String, String> parameters = null;
        if (!StringUtils.isEmpty(jsonReplacementValues)) {
            parameters = Splitter.on(",").withKeyValueSeparator(":").split(jsonReplacementValues);
        }
        return parameters;
    }

    // >>> ESTE MÉTODO DEBE IR AQUÍ, ANTES DEL CIERRE DE LA CLASE <<<
    @Given("^An account created in Clockify and x-api-key '(.*)' generated$")
    public static void AnAccountCreatedInClockifyAndTokenGenerated(String token){
        Servicios.X_API_KEY.set(token);
    }

} // <--- Única llave de cierre de la clase