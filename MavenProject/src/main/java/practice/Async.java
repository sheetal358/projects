package practice;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import org.asynchttpclient.Dsl;
import org.asynchttpclient.Response;

public class Async {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		Future<Response> res = Dsl.asyncHttpClient().prepareGet("https://reqres.in/api/users?delay=5").execute();
		
		Response response = res.get();
		System.out.println(response.getStatusCode());
		
		
	}

}
