package services;

import api.model.allprojects.AllProjectResponse;
import api.model.workspace.WorkspaceResponse;
import com.crowdar.api.rest.Response;
import com.crowdar.core.PropertyManager;
import org.springframework.web.client.RestClientException;
import java.util.HashMap;
import java.util.Map;

public class AllProjectServices  extends Services {

//    public static Response get(String jsonName) {
//        try {
//            return get(jsonName, AllProjectResponse[].class, setParams());
//        } catch (RestClientException e) {
//            return get(jsonName, AllProjectResponse.class, setParams());
//        } catch (Exception e) {
//            return null;
//        }
//
//    }
public static Response get(String jsonName) {
    return get(jsonName, AllProjectResponse[].class,setParams());
}

    private static Map<String, String> setParams() {
        Map<String, String> params = new HashMap<String, String>();
        params.put("base.url", PropertyManager.getProperty("base.api.url"));
        params.put("api-key",PropertyManager.getProperty("api.key"));
        //params.put("workspace_id", PropertyManager.getProperty("workspace_id"));

        //System.out.println("******************** Workspace setParams :" + Services.WORKSPACE_ID.get());
        //System.out.println("******************** PropertyManager :" + PropertyManager.getProperty("workspace_id"));
        params.put("workspace_id", Services.WORKSPACE_ID.get());
        return params;
    }
}
