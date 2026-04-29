package online.ramongp.labcontrol.utils;

import com.jcraft.jsch.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SshUtils {
    private final static String DEFAULT_USERNAME = "username";
    private final static String DEFAULT_PASSWORD = "password";
    private final static int DEFAULT_PORT = 8022;

    private List<Session> devices;

    public SshUtils() {
        this.devices = new ArrayList<>();
    }

    public boolean connect(String ipAddress) {
        try {
            JSch jsch = new JSch();
            Session session= jsch.getSession(DEFAULT_USERNAME, ipAddress, DEFAULT_PORT);
            session.setConfig("StrictHostKeyChecking", "no");
            session.setPassword(DEFAULT_PASSWORD);

            session.connect();

            devices.add(session);

            return true;
        } catch (JSchException e) {
            return false;
        }
    }
}
