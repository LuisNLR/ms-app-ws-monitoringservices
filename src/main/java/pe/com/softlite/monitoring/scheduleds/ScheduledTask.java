package pe.com.softlite.monitoring.scheduleds;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import pe.com.softlite.monitoring.service.Monitoring;

@Component
@EnableScheduling
public class ScheduledTask {
	
	public static final Logger LOGGER = LoggerFactory.getLogger(ScheduledTask.class);
	
	@Autowired
	private Monitoring monitoringService;

//	@Scheduled(cron = "0 * 7-17 ? * MON-FRI")
	public void taskMonitoring() {
		monitoringService.monitoringServices();
		LOGGER.info(":::: Monitoreo de salud de servicios : ");
	}
	
	@Scheduled(cron = "0 * * ? * *")
	public void taskActiveMonitoring() {
		LOGGER.info(":::: Monitoreo para que este servicio no se quede inactivo ");
	}
	
}
