package api.model.workspace;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
@Getter
@Setter

public class WorkspaceResponse {
    public String cakeOrganizationId;
    public CostRate costRate;
    public ArrayList<Currency> currencies;
    public String featureSubscriptionType;
    public ArrayList<String> features;
    public HourlyRate hourlyRate;
    public String id;
    public String imageUrl;
    public ArrayList<Membership> memberships;
    public String name;
    public Subdomain subdomain;
    public WorkspaceSettings workspaceSettings;
}
