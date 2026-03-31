import ScrapingMagicBrick.PropertyDataExtractor;
import java.io.IOException;

public class MagicBrickDemo {
    
    public static void main(String[] args) throws IOException, InterruptedException {
    
        PropertyDataExtractor extractor = new PropertyDataExtractor("Kozhikode");
        extractor.extractAndWrite();
        
        System.out.println("Data extraction completed!");
    
    }
}
