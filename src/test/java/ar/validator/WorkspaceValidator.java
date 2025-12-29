package ar.validator;
import api.model.workspace.WorkspaceResponse;
import com.crowdar.api.rest.APIManager;
import org.testng.Assert;
import services.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WorkspaceValidator {
    public static void validate()
    {    // Obtener la respuesta como un array de WorkspaceResponse
         WorkspaceResponse[] workspaces = (WorkspaceResponse[]) APIManager.getLastResponse().getResponse();
         if (workspaces.length > 0) {
             System.out.println("betzy ******************** Workspace ID :" + workspaces[0].getId()+" "+ workspaces[0].getName());
             Services.WORKSPACE_ID.set(workspaces[0].getId());
         }
        // Assert.assertNotNull(response[0].getId(), "The ID field is not mull");
    }

}
