package iot.server;

import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public interface IoTDataService {
    @WebMethod
    String reportData(String deviceId, double temperature, double humidity);

    @WebMethod
    String queryDevice(String deviceId);

    @WebMethod
    String listDevices();
}
