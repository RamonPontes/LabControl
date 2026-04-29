package online.ramongp.labcontrol.utils;

import com.jcraft.jsch.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SshUtils {
    private final static String DEFAULT_USERNAME = "username";
    private final static String DEFAULT_PASSWORD = "password";
    private final static int DEFAULT_PORT = 8022;

    // IpAddress -> Session
    private Map<String, Session> devices;

    public SshUtils() {
        this.devices = new HashMap<>();
    }

    public boolean connect(String ipAddress) {
        if (devices.containsKey(ipAddress)) {
            if (devices.get(ipAddress).isConnected()) {
                return true;
            } else {
                devices.remove(ipAddress);
            }
        }

        try {
            JSch jsch = new JSch();
            Session session= jsch.getSession(DEFAULT_USERNAME, ipAddress, DEFAULT_PORT);
            session.setConfig("StrictHostKeyChecking", "no");
            session.setPassword(DEFAULT_PASSWORD);

            session.connect();

            devices.put(ipAddress, session);

            return true;
        } catch (JSchException e) {
            return false;
        }
    }

    public void disconnect(String ipAddress) {
        devices.remove(ipAddress);
    }
}
