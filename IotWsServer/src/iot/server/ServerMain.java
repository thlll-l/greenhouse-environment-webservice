package iot.server;

import javax.xml.ws.Endpoint;

public class ServerMain {

    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8080/iot", new IoTDataServiceImpl());
        System.out.println("服务已启动: http://localhost:8080/iot?wsdl");
    }
}
