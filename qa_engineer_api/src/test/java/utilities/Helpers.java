package utilities;

import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Helpers {
    public static String generateUsername() {
        String randomSuffix = UUID.randomUUID().toString().substring(0, 5);
        return "gjorgjija_" + randomSuffix;
    }

    public static String generateEmail() {
        String randomEmail = "gjorgjija_" + UUID.randomUUID().toString().substring(0, 5);
        return randomEmail + "@reqres.com";
    }

    public static String generateRandomPassword() {
        String randomSuffix = UUID.randomUUID().toString().substring(0, 15);
        return "pswd_" + randomSuffix;
    }

    public static void assertUserObjectKeys(List<String> keys){
        HashMap<String, String> userKeys = new HashMap<>();
        userKeys.put(keys.get(0), "last_name");
        userKeys.put(keys.get(1), "id");
        userKeys.put(keys.get(2), "avatar");
        userKeys.put(keys.get(3), "first_name");
        userKeys.put(keys.get(4), "email");
        for (Map.Entry<String, String> entry : userKeys.entrySet()) {
            Assert.assertEquals(entry.getKey(), entry.getValue());
        }
    }
}
