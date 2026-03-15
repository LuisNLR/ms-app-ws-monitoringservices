package pe.com.softlite.monitoring.service.imp;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import pe.com.softlite.dtos.DataServiceStatus;
import pe.com.softlite.dtos.Health;
import pe.com.softlite.monitoring.service.Monitoring;

@Service
public class MonitoringImp implements Monitoring {
	
	public static final Logger LOGGER = LoggerFactory.getLogger(MonitoringImp.class);
	
	@Value("${apis.services.list}")
	private String[] servicesList;

	@Override
	public List<DataServiceStatus> monitoringServices() {
		List<DataServiceStatus> servicesInactiveList = new ArrayList<>();
		for (int i=0;i<servicesList.length;i++) {
			Health healt = getHealthService(servicesList[i]);
			if(!isActiveHealth(healt)) {
				String nameService = getNameService(servicesList[i]);
				DataServiceStatus serviceStatus = new DataServiceStatus(nameService, servicesList[i], healt);
				servicesInactiveList.add(serviceStatus);
			}
		}
		notifyFailed(servicesInactiveList);
		return servicesInactiveList;
	}
	
	@Override
	public Health getHealthService(String uri) {
		HttpClient httpClient = null;
        HttpRequest request = null;
        HttpResponse<String> httpResponse = null;
        Health health = null;
        String apiUri = uri;
        try {
            httpClient = HttpClient.newHttpClient();
            request = HttpRequest.newBuilder()
                        .uri(URI.create(apiUri))
                      //.uri(URI.create("http://localhost:8093/ms-app-ws-authentication/actuator/health"))
                        .header("Content-Type", "application/json")
                        .version(HttpClient.Version.HTTP_1_1)
                        .GET()
                        .build();

            httpResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            ObjectMapper objectMapper = new ObjectMapper();
            health = objectMapper.readValue(httpResponse.body(), Health.class);
        } catch (Exception e) {
        	LOGGER.error(":::: Proceso de monitoreo de servicios. Error message :", e.getMessage());
        	LOGGER.error(e.getLocalizedMessage(), e);
        }
        return health;
	}

	@Override
	public boolean isActiveHealth(Health health) {
		if(health!=null && health.getStatus().equals("UP")) {
            return true;
        }
		return false;
	}

	@Override
	public void notifyFailed(List<DataServiceStatus> servicesInactiveList) {
		// TODO Auto-generated method stub
		
	}
	
	private String getNameService(String uri) {
		int posIni = uri.indexOf(".com/") + ".com/".length();
		int posFin = uri.indexOf("/actuator");
		String name = uri.substring(posIni, posFin);

		return name;
	}
	
//	public static void main(String args[]) {
////		String uri = "https://ms-app-ws-sistradoc.onrender.com/ms-app-ws-sistradoc/actuator/health";
//		String uri = "https://ms-app-ws-authentication.onrender.com/ms-app-ws-authentication/actuator/health";
//		int posIni = uri.indexOf(".com/") + ".com/".length();
//		System.out.println("pos ini: " + posIni);
//		int posFin = uri.indexOf("/actuator");
//		System.out.println("pos fin: " + posFin);
//		
//		String name = uri.substring(posIni, posFin);
//		System.out.println("name service: " + name);
//	}

}
