package com.automation.utils;

import org.json.JSONObject;
import java.io.File;
import java.nio.file.Files;

public class TicketDataReader {

    private static JSONObject jsonObject;

    static {
        try {
            String path = "src/test/resources/ticketData.json";
            String content = new String(Files.readAllBytes(new File(path).toPath()));
            jsonObject = new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getPriority(String key) {
        return jsonObject.getJSONObject(key).getString("priority");
    }

    public static String getCategory(String key) {
        return jsonObject.getJSONObject(key).getString("category");
    }

    public static String getSubject(String key) {
        return jsonObject.getJSONObject(key).getString("subject");
    }

    public static String getDescription(String key) {
        return jsonObject.getJSONObject(key).getString("description");
    }

    public static String getAttachment(String key) {
        return jsonObject.getJSONObject(key).getString("attachment");
    }
}
