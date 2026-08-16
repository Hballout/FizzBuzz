package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonReader {
    public static List<String> getPromoTexts(String language) {
        List<String> texts = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(
                    new File("src/test/resources/testdata/promoData.json"));

            JsonNode languages = root.get("languages");
            for (JsonNode languageNode : languages) {
                String languageCode =  languageNode.get("language").asText();

                if (languageCode.equals(language)) {
                    JsonNode textArray =
                            languageNode.get("texts");

                    for (JsonNode text : textArray) {
                        texts.add(text.asText());
                    }
                    break;
                }
            }
        }
        catch (IOException e) {
            throw new RuntimeException(
                    "Failed to read promo test data",
                    e );
        }
        return texts;
    }
    public static String getLoginUsername() {
        try { ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(new File("src/test/resources/testData/loginData.json"));

            return root.get("username").asText();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getLoginPassword() {
        try { ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(
                    new File("src/test/resources/testData/loginData.json")
            );

            return root.get("password").asText();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}