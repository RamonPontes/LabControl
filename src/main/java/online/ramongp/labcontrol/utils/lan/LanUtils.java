package online.ramongp.labcontrol.utils.lan;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

@Service
public class LanUtils {
    private final static int TIMEOUT = 1500;
    private final static String SUBNET = "192.168.1.";

    private List<String> devices;

    public LanUtils() {
        this.devices = new ArrayList<>();
   }

    private void pingAllDevices() throws IOException {
        for (int i = 0; i <= 255; i++) {
            String ipAddress = SUBNET + i;
            InetAddress address  = InetAddress.getByName(ipAddress);

            if (address.isReachable(TIMEOUT)) {
                devices.add(ipAddress);
            }
        }
    }

    public List<String> getDevices() {
        return devices;
    }
}
