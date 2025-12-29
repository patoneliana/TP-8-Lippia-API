package ar.validator;
import api.model.project.HourlyRate;
import api.model.project.*;
import api.model.allprojects.*;
import api.model.project.AddProjectResponse;
import com.crowdar.api.rest.APIManager;
import org.testng.Assert;
import services.Services;
import java.util.Random;

public class ProjectValidator {

    public static void validateProject()
    {    // Obtener la respuesta como un array de WorkspaceResponse
      AllProjectResponse[] projects = (AllProjectResponse[]) APIManager.getLastResponse().getResponse();
        if (projects.length > 0) {
            System.out.println("ana ******************** project ID :" + projects[0].id+"***"+projects[0].name+"----"+ projects[0].workspaceId);
            Services.PROJECT_ID.set(projects[0].id);
        }
        // Assert.assertNotNull(response[0].getId(), "The ID field is not mull");
    }

    public static void validateIdProject()
    {    // Obtener la respuesta como un array de WorkspaceResponse
        AddProjectResponse newProject = (AddProjectResponse) APIManager.getLastResponse().getResponse();
        if (newProject != null) {
            Services.PROJECT_ID.set(newProject.id);
            System.out.println("BetAna ********************  new project ID :" + newProject.id);
        }
    }

    public static void validateNameProject()
    {    // Obtener la respuesta como un array de WorkspaceResponse
        String projName;
        AddProjectResponse Project = (AddProjectResponse) APIManager.getLastResponse().getResponse();
        if (Project != null) {
            projName= Services.PROJECT_NAME.get();
            Assert.assertEquals(Project.name, projName, "The Name is the same");
            System.out.println("BetAna ********************  PROJECT NAME :" + Services.PROJECT_NAME.get());
        }
    }

//    public static void validateAmountProject()
//    {    HourlyRate hr = new HourlyRate();
//        AddProjectResponse project = (AddProjectResponse) APIManager.getLastResponse().getResponse();
//        if (project != null) {
//            hr = project.hourlyRate;
//            Services.AMOUNT.set(Integer.toString(hr.amount));
//        }
//    }

//    public static void validateCurrencyProject()
//    {
//        HourlyRate hr = new HourlyRate();
//        Random rand = new Random();
//        AddProjectResponse project = (AddProjectResponse) APIManager.getLastResponse().getResponse();
//        if (project != null) {
//            hr = project.hourlyRate;
//            Services.AMOUNT.set(String.valueOf(rand.nextInt(Integer.MAX_VALUE-1)));
//            Services.CURRENCY.set(hr.currency.toString());
//
//
//        }
 //   }



}
