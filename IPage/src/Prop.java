import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
public class Prop {
    private static final Properties properties = new Properties();
    static {
            try (InputStream input = Prop.class.getClassLoader()
                    .getResourceAsStream("config.properties")) {

                properties.load(input);
            }
            catch (IOException e) {
                throw new RuntimeException("Could not load config.properties", e);
            }
        }

        public static String getBaseUrl() {
            return properties.getProperty("baseUrl");}

        public static String getBrowser() {
            return properties.getProperty("browser");}

        public static int getTimeout() {
            return Integer.parseInt(properties.getProperty("timeout"));}
    }
public static void main(String[] args) {

    System.out.println(Prop.getBaseUrl());
    System.out.println(Prop.getBrowser());
    System.out.println(Prop.getTimeout());

}
