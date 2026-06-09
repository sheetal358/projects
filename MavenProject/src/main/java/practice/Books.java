package practice;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.json.JSONObject;

import io.restassured.path.json.JsonPath;

public class Books {
	public static void main(String[] args) {
		
		String userDir = System.getProperty("user.dir");
        String filePath = userDir + File.separator + "src" + File.separator + "main" + File.separator + "java"+ File.separator + "practice"+ File.separator +   "Books.json";
		
        
        try {
			String jsonString = new String(Files.readAllBytes(Paths.get(filePath)));
			
	        
	        JsonPath jp = new JsonPath(jsonString);
	        
	        //Extract the title of the book with the category "fiction".
	        String title = jp.get("store.book.find {it.category == 'fiction'}.title");
	        System.out.println("book title "+title);
	        
	        //Retrieve the price of the bicycle.
	        double price = jp.getDouble("store.bicycle.price");
	        System.out.println(price);
	        
	        //Get the author of the book published on "1988-03-01".
	        String author = jp.getString("store.book.find{it.published == '1988-03-01'}.author");
	        System.out.println(author);
	        
	        //Find out how many books are listed in the store.
	        int count = jp.getList("store.book").size();
	        System.out.println(count);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
        
        
        
        
		
		
		
	}
}
