package services;

import api.model.allprojects.AllProjectResponse;
import com.crowdar.api.rest.Response;
import com.crowdar.core.PropertyManager;
import com.google.cloud.BaseService;
import com.crowdar.api.rest.APIManager;
import api.model.project.AddProjectResponse;
import  services.Services;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;


public class ProjectServices extends Services {

    public static Response post(String jsonName) {
        return post(jsonName, AddProjectResponse.class,setParamsPost());
    }

    public static Response get(String jsonName) {
        return get(jsonName, AddProjectResponse.class,setParamsGet());
    }

    public static Response put(String jsonName) {
        return put(jsonName, AddProjectResponse.class,setParamsPut());
    }

    private static Map<String, String> setParamsPost() {
        Map<String, String> params = new HashMap<String, String>();
        params.put("base.url", PropertyManager.getProperty("base.api.url"));
        params.put("api-key",PropertyManager.getProperty("api.key"));//
        //params.put("workspace_id", PropertyManager.getProperty("workspace_id"));
        params.put("workspace_id", WORKSPACE_ID.get());
        System.out.println("****** WORKSPACE_ID A ************** " + WORKSPACE_ID.get());
        params.put("name_project",PROJECT_NAME.get());
        System.out.println("****** PROJECT_NAME A ************** " + PROJECT_NAME.get());
        return params;
    }
    private static Map<String, String> setParamsGet() {
        Map<String, String> params = new HashMap<String, String>();
        params.put("base.url", PropertyManager.getProperty("base.api.url"));
        params.put("api-key",PropertyManager.getProperty("api.key"));//
        params.put("workspaceId", WORKSPACE_ID.get());
        System.out.println("****** WORKSPACE_ID F ************** " + WORKSPACE_ID.get());
        params.put("projectId", PROJECT_ID.get());
        System.out.println("****** WORKSPACE_ID F ************** " + WORKSPACE_ID.get());
        return params;
    }///v1/workspaces/{{workspaceId}}/projects/{{projectId}}

    private static Map<String, String> setParamsPut() {
        Random rand = new Random();
        Map<String, String> params = new HashMap<String, String>();
        params.put("base.url", PropertyManager.getProperty("base.api.url"));
        params.put("api-key", PropertyManager.getProperty("api.key"));
        params.put("workspaceId", WORKSPACE_ID.get());
        params.put("amount", String.valueOf(rand.nextInt(Integer.MAX_VALUE - 1)));
        params.put("currency", CURRENCY.get());
        return params;
    }
}
