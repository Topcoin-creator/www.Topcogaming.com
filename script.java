import com.facebook.ads.sdk.APIContext;
import com.facebook.ads.sdk.APIException;
import com.facebook.ads.sdk.AdAccount;

public class FacebookIntegration {
    public static void main(String[] args) {
        String accessToken = "YOUR_ACCESS_TOKEN";
        String appSecret = "YOUR_APP_SECRET";
        String appId = "YOUR_APP_ID";

        APIContext context = new APIContext(accessToken, appSecret).enableDebug(true);

        try {
            AdAccount account = new AdAccount("act_<AD_ACCOUNT_ID>", context);
            System.out.println(account.getFieldName());
        } catch (APIException e) {
            e.printStackTrace();
        }
    }
}
