// package com.automation.utils;

// import org.json.JSONObject;
// import java.io.File;
// import java.nio.file.Files;

// public class JsonDataReader {

//     private static JSONObject jsonObject;

//     static {
//         try {
//             String path = "src/test/resources/loginData.json";
//             String content = new String(Files.readAllBytes(new File(path).toPath()));
//             jsonObject = new JSONObject(content);
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     public static String getUsername(String userKey) {
//         return jsonObject.getJSONObject(userKey).getString("username");
//     }

//     public static String getPassword(String userKey) {
//         return jsonObject.getJSONObject(userKey).getString("password");
//     }
// }
package com.automation.utils;

import org.json.JSONObject;
import java.io.File;
import java.nio.file.Files;

public class JsonDataReader {

    private static JSONObject jsonObject;

    static {
        try {
            String path = "src/test/resources/loginData.json";
            String content = new String(Files.readAllBytes(new File(path).toPath()));
            jsonObject = new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOGIN USERNAME
    public static String getUsername(String userKey) {
        return jsonObject.getJSONObject(userKey).getString("username");
    }

    // LOGIN PASSWORD
    public static String getPassword(String userKey) {
        return jsonObject.getJSONObject(userKey).getString("password");
    }

    // GENERIC VALUE READER (For user creation, etc.)
    public static String getValue(String parentKey, String childKey) {
        return jsonObject.getJSONObject(parentKey).getString(childKey);
    }
}
