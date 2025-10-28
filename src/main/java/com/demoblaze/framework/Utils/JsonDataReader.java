package com.demoblaze.framework.Utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonDataReader {

    public static JSONArray readJsonArray(String filePath) {
        try {
            String data = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONArray(data);
        } catch (IOException e) {
            throw new RuntimeException("Unable to read JSON file: " + filePath, e);
        }
    }

    public static JSONObject getJsonObject(String filePath, int index) {
        JSONArray array = readJsonArray(filePath);
        return array.getJSONObject(index);
    }
}
