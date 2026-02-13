package frame4febmockpractice;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;



public class ReadDatafromJson {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		JSONParser par=new JSONParser();
		Object obj = par.parse(new FileReader("./configAppData/appCommonData.json"));
		
	
		JSONObject map=(JSONObject) obj;
		 Object brow = map.get("browser");
		System.out.println(brow);
		
		System.out.println(map.get("url"));
	}
	

}
