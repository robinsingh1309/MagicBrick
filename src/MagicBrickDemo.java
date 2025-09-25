import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import ScrapingMagicBrick.PropertyDataExtractor;
import ScrapingMagicBrick.PropertyInfo;

public class MagicBrickDemo {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		String filePath = "/home/robin/eclipse-workspace/MagicBrickProject/src/csv_data/Delhi_NCR_property_data.csv";

        try (FileWriter fileWriter = new FileWriter(filePath)) {
            
            fileWriter.append("Project Name,Developer Name,Image URL,City,Area,Price,Square Foot Price\n");

            // Stream property data directly to CSV
            PropertyDataExtractor propertyDataExtractor = new PropertyDataExtractor("Delhi-NCR");
            propertyDataExtractor.extractAndWrite(fileWriter);

            System.out.println("CSV file written successfully to: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

}