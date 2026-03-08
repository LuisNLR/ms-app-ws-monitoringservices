package pe.com.softlite.dtos;

public class DataServiceStatus {
	
	private String name;
	private String uri;
	private Health health;
	
	public DataServiceStatus() {
		super();
	}
	
	public DataServiceStatus(String name, String uri, Health health) {
		super();
		this.name = name;
		this.uri = uri;
		this.health = health;
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getUri() {
		return uri;
	}

	public void setUri(String uri) {
		this.uri = uri;
	}

	public Health getHealth() {
		return health;
	}
	
	public void setHealth(Health health) {
		this.health = health;
	}
	
}
