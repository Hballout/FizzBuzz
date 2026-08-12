package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonReader {
    public static List<String> getPromoTexts() {
        List<String> texts = new ArrayList<>();
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(
                    new File("src/test/resources/testdata/promoData.json")
            );
            JsonNode promoTexts = root.get("promoTexts");
            for (JsonNode text : promoTexts) {
                texts.add(text.asText());
            }
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        return texts;
    }
}