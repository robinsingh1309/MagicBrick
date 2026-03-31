package ScrapingMagicBrick;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.HttpStatusException;

public class PropertyDataExtractor {

    private static final Logger logger = Logger.getLogger(PropertyDataExtractor.class.getName());
    static Map<String, Integer> cityCode;

    static 
    {
        cityCode = new HashMap<String, Integer>();      // Cochin -> Kochi, Delhi -> Delhi NCR, New Delhi, Thiruvananthpuram -> Trivandrum
        
        cityCode.put("Mumbai", 4320);// <-----> ONGOING     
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
        cityCode.put("Delhi-NCR", 509);        
        cityCode.put("New-Delhi", 2624); 
    }

    private final JsonGenerator jsonGenerator;
    private final int cityCodeValue;
    private final String cityName;

    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private int rowCount = 1;
    private int workbookCount = 0;
    private final int FLUSH_LIMIT = 10_000;

    public PropertyDataExtractor(String cityName) {

        this.cityCodeValue = cityCode.get(cityName);
        this.cityName = cityName;
        this.jsonGenerator = new JsonGenerator();

        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Properties");

        // Create header row
        XSSFRow header = sheet.createRow(0);
        
        header.createCell(0).setCellValue("Project Name");
        header.createCell(1).setCellValue("Developer Name");
        header.createCell(2).setCellValue("Image URL");
        header.createCell(3).setCellValue("City");
        header.createCell(4).setCellValue("Area");
        header.createCell(5).setCellValue("Price");
        header.createCell(6).setCellValue("Square Foot Price");
        header.createCell(7).setCellValue("Description");
        header.createCell(8).setCellValue("Coordinates");
    }

    public void extractAndWrite() throws IOException, InterruptedException {
        
        propertyInfo(1, 0);
        flushWorkbook();
    }

    private void propertyInfo(int page, int groupStart) throws IOException, InterruptedException {
        
        String url = String.format(
                                    MagicBrickUrl.RESIDENTIAL_COMMERCIAL_AGRICULTURAL_NEW_PROJECT.getUrlValue(),
                                    cityCodeValue, page, groupStart
                                  );


        logger.info("Generated URL: " + url);

        try {
            
            String jsonResponse = jsonGenerator.getJsonResponseBody(url, cityCodeValue, cityName);

            if (jsonResponse == null) {
                System.out.println("Null JSON response, stopping at page " + page);
                return;
            }

            JSONObject json = new JSONObject(jsonResponse);
            JSONArray resultList = json.getJSONArray("resultList");

            if (resultList.length() <= 0 || resultList == null) {
                System.out.println("No more results, stopping at page " + page);
                return;
            }

            for (int i = 0; i < resultList.length(); i++) {
            
                JSONObject obj = resultList.getJSONObject(i);

                XSSFRow row = sheet.createRow(rowCount++);
                row.createCell(0).setCellValue(obj.optString("prjname", ""));
                row.createCell(1).setCellValue(obj.optString("devName", ""));
                row.createCell(2).setCellValue(obj.optString("psmImage", ""));
                row.createCell(3).setCellValue(obj.optString("ctName", ""));
                row.createCell(4).setCellValue(obj.optString("lmtDName", ""));
                row.createCell(5).setCellValue(obj.optString("priceD", ""));
                row.createCell(6).setCellValue(obj.optInt("sqFtPrD", 0));
                row.createCell(7).setCellValue(obj.optString("seoDesc", ""));
                row.createCell(8).setCellValue(obj.optString("ltcoordGeo", ""));

                if (rowCount % FLUSH_LIMIT == 0) {
                    
                    flushWorkbook();
                    workbook = new XSSFWorkbook();
                    sheet = workbook.createSheet("Properties");
                    rowCount = 1;

                    XSSFRow header = sheet.createRow(0);
                    header.createCell(0).setCellValue("Project Name");
                    header.createCell(1).setCellValue("Developer Name");
                    header.createCell(2).setCellValue("Image URL");
                    header.createCell(3).setCellValue("City");
                    header.createCell(4).setCellValue("Area");
                    header.createCell(5).setCellValue("Price");
                    header.createCell(6).setCellValue("Square Foot Price");
                    header.createCell(7).setCellValue("Description");
                    header.createCell(8).setCellValue("Coordinates");
                }
            }

            logger.info("Page number : " + page);
            Thread.sleep(2000 + (int)(Math.random() * 500));  // 0.5 to 1.0 second delay

            propertyInfo(page + 1, groupStart + 30);

        } catch (HttpStatusException e) {
            System.out.println("HTTP Error: " + e.getStatusCode() + " at page " + page);
        }
    }

    private void flushWorkbook() throws IOException {
        
        String fileName = String.format("/home/robin/eclipse-workspace/MagicBrick/src/excel_data/%s_data_with_lat%d.xlsx",
                cityName.replace(" ", "_"), workbookCount++);
        
        try (FileOutputStream out = new FileOutputStream(fileName)) {
            workbook.write(out);
            System.out.println("Flushed workbook: " + fileName);
        }
        
        workbook.close();
    }
}
