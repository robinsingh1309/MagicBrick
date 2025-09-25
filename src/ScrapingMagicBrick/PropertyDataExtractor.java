package ScrapingMagicBrick;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class PropertyDataExtractor {
	
	private static final Logger logger = Logger.getLogger(PropertyDataExtractor.class.getName());
	static Map<String, Integer> cityCode;
	
	static 
	{
		cityCode = new HashMap<String, Integer>();		// Cochin -> Kochi, Delhi -> Delhi NCR, New Delhi, Thiruvananthpuram -> Trivandrum
		
		cityCode.put("Mumbai", 4320);
		cityCode.put("Chennai", 5196);	
		cityCode.put("Kolkata", 6903);	
		cityCode.put("Bangalore", 3327);	
		cityCode.put("Hyderabad", 2060);
		cityCode.put("Pune", 4378);
		cityCode.put("Ahmedabad", 2690);
		cityCode.put("Jaipur", 4949);
		cityCode.put("Lucknow", 6317);
		cityCode.put("Chandigarh", 2481);
		cityCode.put("Goa", 2669);
		cityCode.put("Kanpur", 6245);
		cityCode.put("Surat", 2881);
		cityCode.put("Nagpur", 4327);
		cityCode.put("Bhopal", 3808);
		cityCode.put("Indore", 3886);
		cityCode.put("Visakhapatnam", 2202);
		cityCode.put("Vijayawada", 2200);
		cityCode.put("Trichy", 5798);
		cityCode.put("Coimbatore", 5216);
		cityCode.put("Patna", 2453);
		cityCode.put("Jamshedpur", 3225);
		cityCode.put("Agra", 5931);
		cityCode.put("Madurai", 5420);
		cityCode.put("Ranchi", 3284);
		cityCode.put("Meerut", 6354);
		cityCode.put("Vadodara", 2899);
		cityCode.put("Varanasi", 6586);
		cityCode.put("Raipur", 2562);
		cityCode.put("Nashik", 4339);
		cityCode.put("Rajkot", 2859);
		cityCode.put("Kozhikode", 3649);
		cityCode.put("Jodhpur", 4957);
		cityCode.put("Aurangabad", 4139);
		cityCode.put("Dhanbad", 3198);
		cityCode.put("Jabalpur", 3889);
		cityCode.put("Kota", 4978);
		cityCode.put("Kochi", 3637);
		cityCode.put("Trivandrum", 1200049);
		cityCode.put("Delhi-NCR", 509);     // ONGOING........
		cityCode.put("New-Delhi", 2624);	
	}

	
	private JsonGenerator jsonGenerator;
    int cityCodeValue;

    public PropertyDataExtractor(String cityName) {
        this.cityCodeValue = cityCode.get(cityName);
        jsonGenerator = new JsonGenerator();
    }

    public void extractAndWrite(FileWriter fileWriter) throws IOException, InterruptedException {
        propertyInfo(1, 0, fileWriter);
    }

    private void propertyInfo(int page, int groupStart, FileWriter fileWriter) throws IOException, InterruptedException {
    	
        String residential_commercial_agricultural_url = String.format(
															            MagicBrickUrl.RESIDENTIAL_COMMERCIAL_AGRICULTURAL_NEW_PROJECT.getUrlValue(),
															            cityCodeValue,
															            page,
															            groupStart
												        	);

        logger.info("Generated URL: " + residential_commercial_agricultural_url);

        try {
        	
            String jsonResponse = jsonGenerator.getJsonResponseBody(residential_commercial_agricultural_url, cityCodeValue, getCityNameByCode(cityCodeValue));

            if (jsonResponse == null) {
                System.out.println("Null JSON response, stopping at page " + page);
                return;
            }

            List<PropertyInfo> propertDataList = JSONDataExtract.getDataFromJSON(jsonResponse);

            if (propertDataList.isEmpty()) {
                System.out.println("No more results, stopping at page " + page);
                return;
            }

            for (PropertyInfo property : propertDataList) {
            	
                fileWriter.append(property.getProject_name()).append(",");
                fileWriter.append(property.getDeveloper_name()).append(",");
                fileWriter.append(property.getProject_image_url()).append(",");
                fileWriter.append(property.getProject_location_city()).append(",");
                fileWriter.append(property.getProject_area_location()).append(",");
                fileWriter.append(property.getProject_price()).append(",");
                fileWriter.append(String.valueOf(property.getProject_square_foot_price())).append("\n");
                
            }

            logger.info("Page number : " + page);
            logger.info("Group start: " + groupStart + "\n");

            fileWriter.flush();

            Thread.sleep(3000 + (int)(Math.random() * 2000));

            propertyInfo(page + 1, groupStart + 30, fileWriter);

        } catch (org.jsoup.HttpStatusException e) {
            System.out.println("HTTP Error: " + e.getStatusCode() + " at page " + page);
        }
    }

    private String getCityNameByCode(int code) {
    	
        for (Map.Entry<String, Integer> entry : cityCode.entrySet()) {
        	
            if (entry.getValue() == code) {
                return entry.getKey();
            }
            
        }
        
        return "Unknown";
    }
}