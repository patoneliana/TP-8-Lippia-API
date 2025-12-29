package services;

import api.model.workspace.WorkspaceResponse;
import com.crowdar.api.rest.APIManager;
import com.crowdar.api.rest.Response;
import com.crowdar.core.PropertyManager;

import java.util.HashMap;
import java.util.Map;

public class WorkSpaceServices extends Services{
    public static Response get(String jsonName) {
        return get(jsonName, WorkspaceResponse[].class,setParams());
}

private static Map<String, String> setParams() {
        Map<String, String> params = new HashMap<String, String>();
        params.put("base.url", PropertyManager.getProperty("base.api.url"));
        params.put("api-key", PropertyManager.getProperty("api.key"));
        return params;
}

}
