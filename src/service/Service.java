package service;

import utils.JsonUtil;

public class DataService {

    public String processData(String inputJson) {

        int[] numbers = JsonUtil.extractNumbers(inputJson);

        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }

        double avg = numbers.length == 0 ? 0 : (double) sum / numbers.length;

        return JsonUtil.buildResponse(sum, avg);
    }
}
