package Browser;
import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class Utility {

	public static  String properties(String data) throws Exception { //Url
		String propertiesData = null;
		try {
//			String filesPath = System.getProperty("user.dir") + "/src/main/resources/Configure.properties";
			String filePath = System.getProperty("user.dir") 
					+File.separator+"src"
					+File.separator+"main"
					+File.separator+"resources"
					+File.separator+"Configure.Properties";
			FileReader reader = new FileReader(filePath);
			
			Properties p = new Properties();
			p.load(reader);
			propertiesData = p.getProperty(data);
			
		}
		catch (Exception e){
			System.out.println("Properties : "+ e);
		}
		
		return propertiesData;
		
	}
}
