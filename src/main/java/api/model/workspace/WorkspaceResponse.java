package api.model.workspace;

public class WorkspaceResponse {
    private String id;
    private String name;
    private String imageUrl;
    private WorkspaceSettings workspaceSettings;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public WorkspaceSettings getWorkspaceSettings() { return workspaceSettings; }
    public void setWorkspaceSettings(WorkspaceSettings workspaceSettings) { this.workspaceSettings = workspaceSettings; }

}
