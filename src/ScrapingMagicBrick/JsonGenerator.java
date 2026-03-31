package ScrapingMagicBrick;

import java.io.IOException;

import org.jsoup.Connection;
import org.jsoup.Connection.Response;
import org.jsoup.Jsoup;


public class JsonGenerator {

    public String getJsonResponseBody(String webUrl, int cityCode, String cityName) throws IOException {

        String cookie = "trackerCookie=google_paid_brand_1_desk_chennai; firstInteractionCookie=P; paidInteractionCookie=Y; cookieDtfirstIntr=20260206; jacketAdCookie=Y; HDSESSIONID=778933c9-08b6-48cc-bf40-01ca420f0933; userNTrackId=192ab3d4-77c9-4936-a699-b3f0f197e3d4; NOEU=new; previousTab=tabBUY; semAttributesCookie=External%23%7C%7C%7C%7C%7Cgoogle_paid_brand_1_desk_chenn%7Chttps%3A%2F%2Fwww.google.com%2F; JSESSIONID=EA79B41C198E5A4A5B69884C9CC4091F-n2.13143; GEN_RMB=1608873%2C1608839%2C1608951%2C1609043%2C1609423%2C1609379%2C1609421%2C1609625%2C1610027%2C1612759%2C1612761%2C1612765%2C1612757%2C1613191%2C1613185%2C1613539%2C1613535%2C1613537%2C1609449%2C1610085%2C1610611%2C1610739%2C1610783%2C1610743%2C1610819%2C1610945%2C1611015%2C1611349%2C1611415%2C1611413%2C1611417%2C1611719%2C1611727%2C1612425%2C1612437%2C1612769%2C1612745%2C1612819%2C1612841%2C1612789%2C1612785%2C1612813%2C1612821%2C1612991%2C1613061%2C1613139%2C1613503%2C1613501%2C1609451%2C1612441%2C1612773%2C1612839%2C1612837%2C1612521%2C1612771; SHWN_GEN_RMB=1613501; _gid=GA1.2.1519033912.1770358107; _gcl_gs=2.1.k1$i1770358104$u177991481; _gcl_au=1.1.209891034.1770358107; alertRaisedCount=1; npsId=956166; _gac_UA-492553-10=1.1770358121.Cj0KCQiAnJHMBhDAARIsABr7b87qTzpygAopgcQTMNMW-qaYWNeligJ88htDSWgfR3dDjnBsQiGC9GoaAiP7EALw_wcB; _gcl_aw=GCL.1770358124.Cj0KCQiAnJHMBhDAARIsABr7b87qTzpygAopgcQTMNMW-qaYWNeligJ88htDSWgfR3dDjnBsQiGC9GoaAiP7EALw_wcB; _fbp=fb.1.1770358124434.578301935129952497; _col_uuid=3c920968-56ed-4355-8a97-43be1f1f2335-hvi4; undefined=; onFocusTab=; SEARCHSESSIONID=269f53d4-f423-41e8-b7ac-1fc9861ddefe; luxuryCookie=N; projectCategory=B; cityCookie=3649; cityCode=3649; propCategory=Residential; SRPSESSIONID=YWU4MjkyMjYtM2E3NC00MTMxLTg2OTEtM2Y5MDBkNzVjODNk; psmIds=; mbRecommendationCookies=pageType%3Dproperty%7ClistType%3DS%7CpropType%3D10002%2C10003%2C10021%2C10022%7Ccity%3D3649%7CcompleteCityCode%3D3649; SS_RMB=; cityNameTTvl=Kozhikode; _clck=1mq6924%5E2%5Eg3c%5E0%5E2228; mbNps=Y; propertyExcludeId=; cityNameCookie=Kozhikode; uniqUserSearchId=7565a9b9af7049bdac1d938e949e9fffae829226_1770359211645; subPropertyTypeCookie=10002%2C10003%2C10021%2C10022; subPropertyType=Multistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment; propertyTypeCookie=Multistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment; _gat_UA-492553-10=1; _ga=GA1.2.1045334675.1770358107; _clsk=r755bz%5E1770359213772%5E4%5E0%5Ea.clarity.ms%2Fcollect; rs-data=%5B%7B%22searchParams%22%3A%7B%22city%22%3A%22Kozhikode%22%2C%22ltName%22%3Anull%2C%22cityCode%22%3A%223649%22%2C%22ltCode%22%3Anull%2C%22category%22%3A%22Buy%22%2C%22propTy%22%3A%22Flat%22%7D%2C%22bhk%22%3Anull%2C%22propCt%22%3A%22153%22%2C%22url%22%3A%22https%3A%2F%2Fmagicbricks.com%2Fproperty-for-sale%2Fresidential-real-estate%3F%26proptype%3DMultistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment%26cityName%3DKozhikode%26page%3D2%26groupstart%3D30%26offset%3D0%26maxOffset%3D4%26sortBy%3DpremiumRecent%26postedSince%3D-1%26isNRI%3DN%26multiLang%3Den%22%2C%22budMin%22%3Anull%2C%22budMax%22%3Anull%2C%22date%22%3A%222026-02-06T11%3A57%3A06Z%22%2C%22propCat%22%3A%22Residential%22%7D%2C%7B%22searchParams%22%3A%7B%22city%22%3A%22Patna%22%2C%22ltName%22%3Anull%2C%22cityCode%22%3A%222453%22%2C%22ltCode%22%3Anull%2C%22category%22%3A%22Buy%22%2C%22propTy%22%3A%22Flat%22%7D%2C%22bhk%22%3Anull%2C%22propCt%22%3A%221272%22%2C%22url%22%3A%22https%3A%2F%2Fmagicbricks.com%2Fproperty-for-sale%2Fresidential-real-estate%3F%26proptype%3DMultistorey-Apartment%2CBuilder-Floor-Apartment%2CPenthouse%2CStudio-Apartment%26cityName%3DPatna%26page%3D43%26groupstart%3D29%26offset%3D63%26maxOffset%3D76%26sortBy%3DpremiumRecent%26postedSince%3D-1%26isNRI%3DN%26multiLang%3Den%22%2C%22budMin%22%3Anull%2C%22budMax%22%3Anull%2C%22date%22%3A%222025-10-29T12%3A06%3A46Z%22%2C%22propCat%22%3A%22Residential%22%7D%5D; _ga_Y3D9LD1B01=GS2.1.s1770358106$o1$g1$t1770359226$j47$l0$h0";

        Response response = Jsoup.connect(webUrl)
                                    .userAgent("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Safari/537.36")
                                    .header("accept", "application/json, text/plain, */*")
                                    .header("accept-encoding", "gzip, deflate, br, zstd")
                                    .header("cookie", cookie)
                                    .timeout(40000)
                                    .method(Connection.Method.GET)
                                    .ignoreContentType(true)
                                    .execute();

        return response.body();
    }
}
