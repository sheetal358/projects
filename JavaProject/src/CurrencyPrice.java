import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CurrencyPrice {
	public static void main(String[] args) {
		
		String userDir = System.getProperty("user.dir");
        String filePath = userDir + File.separator + "src" + File.separator + "currencyPrice.json";
		
        String jsonString;
        
        try {
			jsonString = new String(Files.readAllBytes(Paths.get(filePath)));
			
			//JsonPath js = new JsonPath(jsontring);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        
        
        
		
		
		
	}
}
