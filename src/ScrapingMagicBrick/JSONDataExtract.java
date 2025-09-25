package ScrapingMagicBrick;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;


public class JSONDataExtract {
	
	public static List<PropertyInfo> getDataFromJSON(String responseBody)
	{	
		List<PropertyInfo> productLists = new ArrayList<>();

		JSONObject jsonResponse = new JSONObject(responseBody);

		JSONArray resultListArrayObjects = jsonResponse.getJSONArray("resultList");

		for (int i = 0; i < resultListArrayObjects.length(); i++) {
			
			JSONObject currObject = resultListArrayObjects.getJSONObject(i);
			
			String prjname = currObject.optString("prjname", "N/A");
			String devName = currObject.optString("devName", "N/A");

			String psmImage = currObject.optString("psmImage", "");
			String priceD = currObject.optString("priceD", "N/A");
			int sqFtPrD = currObject.optInt("sqFtPrD", 0);

			String lmtDName = currObject.optString("lmtDName", "N/A");
			String ctName = currObject.optString("ctName", "N/A");
			
			PropertyInfo propertyInfo = new PropertyInfo(prjname, devName, psmImage, priceD, sqFtPrD, lmtDName, ctName);
			
			productLists.add(propertyInfo);
		}
		
		return productLists;
	}
	
}