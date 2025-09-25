package ScrapingMagicBrick;

public class PropertyInfo {

	private String project_name;
	private String developer_name;
	
	private String project_image_url;
	
	private String project_price;
	private int project_square_foot_price;
	
	private String project_area_location;
	private String project_location_city;
	
	public PropertyInfo( String project_name, String developer_name, String project_image_url, 
			String project_price, int project_square_foot_price, String project_area_location, 
			String project_location_city ) 
	
	{
		this.project_name = project_name;
		this.developer_name = developer_name;
		this.project_image_url = project_image_url;
		this.project_price = project_price;
		this.project_square_foot_price = project_square_foot_price;
		this.project_area_location = project_area_location;
		this.project_location_city = project_location_city;
	}

	public String getProject_name() {
		return project_name;
	}

	public String getDeveloper_name() {
		return developer_name;
	}

	public String getProject_image_url() {
		return project_image_url;
	}

	public String getProject_price() {
		return project_price;
	}

	public int getProject_square_foot_price() {
		return project_square_foot_price;
	}

	public String getProject_area_location() {
		return project_area_location;
	}

	public String getProject_location_city() {
		return project_location_city;
	}
	
}