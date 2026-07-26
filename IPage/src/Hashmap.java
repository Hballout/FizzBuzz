import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Hashmap {
   public static Map <String, String>  filterTestData( HashMap<String,String> testData){
       return testData.entrySet()
               .stream()
               .filter(entry -> entry.getValue().length() > 5)
               .collect(Collectors.toMap(
                       Map.Entry :: getKey,
                       Map.Entry ::getValue
               ));
   }}
public static void main(String[] args){
       HashMap<String, String> Data = new HashMap<>();
       Data.put("Username","Haneen");
       Data.put("Id","12345");
       Data.put("Country", "Jordan");
       Data.put("City","Amman");

       Map<String,String> result = Hashmap.filterTestData(Data);
       System.out.println(result);

}

