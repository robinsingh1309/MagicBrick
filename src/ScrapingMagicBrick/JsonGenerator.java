package ScrapingMagicBrick;

import java.io.IOException;

import org.jsoup.Connection;
import org.jsoup.Connection.Response;
import org.jsoup.Jsoup;

public class JsonGenerator {

    public String getJsonResponseBody(String webUrl, int cityCode, String cityName) throws IOException {
    	
        String cookie = "firstInteractionCookie=F; "
                + "cityCookie=" + cityCode + "; "
                + "cityCode=" + cityCode + "; "
                + "cityNameCookie=" + cityName + "; "
                + "cityNameTTvl=" + cityName;

        Response response = Jsoup.connect(webUrl)
                .header("accept", "text/plain, */*; q=0.01")
                .header("content-type", "application/json")
                .header("cookie", cookie) 
                .timeout(20000)
                .method(Connection.Method.GET)
                .ignoreContentType(true)
                .execute();

        return response.body();
    }
}