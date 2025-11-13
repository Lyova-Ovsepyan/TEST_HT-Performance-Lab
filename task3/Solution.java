import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            System.err.println("Использование: java Solution <path_to_values.json> <path_to_tests.json> <path_to_report.json>");
            return;
        }

        String pathToVals = args[0];
        String pathToTests = args[1];
        String pathToReport = args[2];

        String valsJsonStr = new String(Files.readAllBytes(Paths.get(pathToVals)));
        String testsJsonStr = new String(Files.readAllBytes(Paths.get(pathToTests)));

        JSONArray valsArray = new JSONArray(valsJsonStr);
        JSONObject testsStructure = new JSONObject(testsJsonStr);

        Map<Integer, String> idToValueMap = new HashMap<>();
        for (int i = 0; i < valsArray.length(); i++) {
            JSONObject entry = valsArray.getJSONObject(i);
            idToValueMap.put(entry.getInt("id"), entry.getString("value"));
        }

        JSONObject finalReport = processJsonNode(testsStructure, idToValueMap);

        Files.write(Paths.get(pathToReport), finalReport.toString(2).getBytes());
    }

    private static Object processJsonNode(Object node, Map<Integer, String> map) {
        if (node instanceof JSONObject) {
            JSONObject obj = (JSONObject) node;
            JSONObject resultObj = new JSONObject();

            for (String key : obj.keySet()) {
                Object value = obj.get(key);

                if ("id".equals(key)) {
                    resultObj.put(key, value);
                } else if ("value".equals(key)) {
                    int id = obj.getInt("id");
                    String foundValue = map.getOrDefault(id, "");
                    resultObj.put(key, foundValue);
                } else if ("values".equals(key) && value instanceof JSONArray) {
                    JSONArray arr = (JSONArray) value;
                    JSONArray processedArr = new JSONArray();
                    for (int i = 0; i < arr.length(); i++) {
                        processedArr.put(processJsonNode(arr.get(i), map));
                    }
                    resultObj.put(key, processedArr);
                } else {
                    resultObj.put(key, value);
                }
            }
            return resultObj;
        } else if (node instanceof JSONArray) {
            JSONArray arr = (JSONArray) node;
            JSONArray resultArr = new JSONArray();
            for (int i = 0; i < arr.length(); i++) {
                resultArr.put(processJsonNode(arr.get(i), map));
            }
            return resultArr;
        }
        return node;
    }
}