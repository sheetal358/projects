package practice;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.json.JSONObject;

import io.restassured.path.json.JsonPath;

public class CurrentPrice {
	public static void main(String[] args) {
		
		String userDir = System.getProperty("user.dir");
        String filePath = userDir + File.separator + "src" + File.separator + "main" + File.separator + "java"+ File.separator + "practice"+ File.separator +   "currentPrice.json";
		
        String jsonString;
        
        try {
			jsonString = new String(Files.readAllBytes(Paths.get(filePath)));
			
			//JSONObject jsonObject = new JSONObject(jsonString);
	        //JSONObject bpi = jsonObject.getJSONObject("bpi");
	        
	        JsonPath jp = new JsonPath(jsonString);
	        double rate = jp.getDouble("bpi.USD.rate_float");
	        System.out.println("usd1 "+rate);
	        
	        
	        double usd = bpi.getJSONObject("USD").getDouble("rate_float");
	        double gbp = bpi.getJSONObject("GBP").getDouble("rate_float");
	        double eur = bpi.getJSONObject("EUR").getDouble("rate_float");
	        System.out.println(usd);
	        System.out.println(gbp);
	        System.out.println(eur);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
        
        
        
        
		
		
		
	}
}
