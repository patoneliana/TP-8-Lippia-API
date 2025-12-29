package api.model.project;
import java.util.ArrayList;
public class AddProjectResponse{
    public String id;
    public String name;
    public String workspaceId;
    public boolean billable;
    public String clientId;
    public String color;
    public CostRate costRate;
    public Estimate estimate;
    public HourlyRate hourlyRate;
    public boolean isPublic;
    public ArrayList<Membership> memberships;
    public String note;
    public ArrayList<Task> tasks;
    public Object budgetEstimate;
    public Object estimateReset;
}
