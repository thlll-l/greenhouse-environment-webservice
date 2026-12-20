package iot.server;

import javax.jws.WebService;
import java.util.LinkedHashMap;
import java.util.Map;

@WebService(endpointInterface = "iot.server.IoTDataService")
public class IoTDataServiceImpl implements IoTDataService {

    private final Map<String, String> deviceData = new LinkedHashMap<String, String>();

    @Override
    public String reportData(String deviceId, double temperature, double humidity) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            return "FAIL: deviceId 不能为空";
        }
        deviceData.put(deviceId, "温度=" + temperature + "℃, 湿度=" + humidity + "%");
        System.out.println("[服务端] 收到上报: " + deviceId + " -> " + deviceData.get(deviceId));
        return "OK: " + deviceId + " 上报成功";
    }

    @Override
    public String queryDevice(String deviceId) {
        String data = deviceData.get(deviceId);
        return data == null ? "NOT_FOUND: 没有该设备的数据" : deviceId + " -> " + data;
    }

    @Override
    public String listDevices() {
        return deviceData.isEmpty() ? "当前没有设备上报数据" : String.join(",", deviceData.keySet());
    }
}
