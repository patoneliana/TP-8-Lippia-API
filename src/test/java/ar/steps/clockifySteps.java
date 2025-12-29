package ar.steps;

import ar.validator.WorkspaceValidator;
import ar.validator.ProjectValidator;
import com.crowdar.core.PageSteps;
import com.crowdar.core.PropertyManager;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import ar.validator.WorkspaceValidator;
import services.Services;

import java.util.Random;
import java.util.UUID;

import static services.Services.*;

public class clockifySteps extends PageSteps {
    @Given("I have an apikey successfully generated")
    public void setApiKey() {
        X_API_KEY.set(PropertyManager.getProperty("api.key"));
    }

    @And("I have enable the name (.*)$")
    public void iHaveEnableTheName(String project_name) {
        PROJECT_NAME.set(project_name + new Random().nextInt(9999)+ "_" + UUID.randomUUID().toString().substring(0, 5));
        System.out.println("****** iHaveEnableTheName ************** PROJECT_NAME :" + project_name  +PROJECT_NAME);
    }

    @And("I get info of my workspace")
    public void iGetInfoOfMyWorkspace() {
        WorkspaceValidator.validate();
    }

    @And("I get info of projects")
    public void iGetInfoOfProjects() { ProjectValidator.validateProject();}

    @And("I get Id of new project")
    public void iGetIdOfNewProject() {  ProjectValidator.validateIdProject();}

    @And("I compare the name's project")
    public void iGetNameOfNewProject() {  ProjectValidator.validateNameProject();}

    @And("I have enable the currencies (.*)$")
    public void iEnableCurrencyofAProject(String currencies) { Services.CURRENCY.set(currencies);}

}
