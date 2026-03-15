package pe.com.softlite.monitoring.service;

import java.util.List;

import pe.com.softlite.dtos.DataServiceStatus;
import pe.com.softlite.dtos.Health;

public interface Monitoring {
	
	public List<DataServiceStatus> monitoringServices();
	
	public Health getHealthService(String uri);
	
	public boolean isActiveHealth(Health health);
	
	public void notifyFailed(List<DataServiceStatus> servicesInactiveList);

}
