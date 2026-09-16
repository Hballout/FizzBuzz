package utils;
import java.io.File; import java.io.FileWriter; import java.io.IOException;
public class AllureEnvironment {
    public static void createEnvironmentFile() {
        File directory = new File("allure-results");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        try (FileWriter writer =
                     new FileWriter("allure-results/environment.properties")
            ) {
            writer.write("Environment="
                            + ConfigReader.getEnvironment()
                            + "\n");
            writer.write("Browser="
                            + ConfigReader.getBrowser()
                            + "\n");
            writer.write("BaseURL="
                            + ConfigReader.getUrl()
                            + "\n"
            );
        }
        catch (IOException e) {
            throw new RuntimeException(
                    "Failed to create Allure environment file", e
            );
        }
    }
}