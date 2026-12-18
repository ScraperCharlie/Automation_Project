package genericUtility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Properties;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class FileUtility {
public String getDataFromProperties(String key) throws Exception {
	FileInputStream fis = new FileInputStream(".//src//main//resources//CommonData//commondata.properties");
	Properties p= new Properties();
	p.load(fis);
	
return	p.getProperty(key);
	
	
	
}
public String getDataFromJson(String key) throws Exception {
	JSONParser jp= new JSONParser();
	
    JSONObject jo= (JSONObject)jp.parse(new FileReader(".src/main/resources/CommonData/commondata.properties"));
    	
	return jo.get(key).toString();
}
}
