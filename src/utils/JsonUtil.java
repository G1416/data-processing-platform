package utils;

public class JsonUtil {

    public static int[] extractNumbers(String json) {

        String cleaned = json.replaceAll("[^0-9,]", "");
        String[] parts = cleaned.split(",");

        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        return nums;
    }

    public static String buildResponse(int sum, double avg) {
        return "{ \"sum\": " + sum + ", \"average\": " + avg + " }";
    }
}
