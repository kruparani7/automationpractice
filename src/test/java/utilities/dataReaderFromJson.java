package utilities;

import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;

public class dataReaderFromJson {
	 public static JSONObject getTestData() {

	        try {
	            FileReader reader = new FileReader("./src/test/resources/testdata.json");
	            JSONTokener tokener = new JSONTokener(reader);
	            JSONObject object = new JSONObject(tokener);
	            return object;

	        } catch (Exception e) {
	            throw new RuntimeException("Failed to read JSON file");
	        }
	    }

}
