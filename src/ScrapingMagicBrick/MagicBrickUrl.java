package ScrapingMagicBrick;

public enum MagicBrickUrl {
	
	RESIDENTIAL_COMMERCIAL_AGRICULTURAL_NEW_PROJECT("https://www.magicbricks.com/mbsrp/propertySearch.html?editSearch=Y&category=S&"
			+ "propertyType=10002,10003,10021,10022,10001,10017,10000,10007,10018,10008,10009,10006,10012,10013,10014,10005,10004&"
			+ "city=%d&page=%d&groupstart=%d&offset=0&sortBy=premiumRecent&postedSince=-1&"
			+ "pType=10002,10003,10021,10022,10001,10017,10000,10007,10018,10008,10009,10006,10012,10013,10014,10005,10004&isNRI=N&multiLang=en");
	
	private String value;
	
	MagicBrickUrl(String url)
	{
		this.value = url;
	}
	
	public String getUrlValue() 
	{
		return value;
	}
	
}