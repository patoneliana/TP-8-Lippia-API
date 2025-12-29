package api.model.allprojects;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;
public class AllProjectResponse{
    public boolean archived;
    public boolean billable;
    public BudgetEstimate budgetEstimate;
    public String color;
    public CostRate costRate;
    public String duration;
    public Estimate estimate;
    public HourlyRate hourlyRate;
    public String id;
    public ArrayList<Membership> memberships;
    public String name;
    public String note;
    public boolean mypublic;
    public boolean template;
    public TimeEstimate timeEstimate;
    public String workspaceId;
}
