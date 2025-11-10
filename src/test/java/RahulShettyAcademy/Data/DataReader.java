package RahulShettyAcademy.Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		
		// read JSON to String
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "\\src\\test\\java\\RahulShettyAcademy\\Data\\PurchaseOrder.json"),
														 StandardCharsets.UTF_8);
		
		//String to HashMap -> using "Jackson Databind" 
		ObjectMapper mapper = new ObjectMapper();
		// return List of Map - {map,map}
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){	
		});
		
		return data;
		
	}

}
