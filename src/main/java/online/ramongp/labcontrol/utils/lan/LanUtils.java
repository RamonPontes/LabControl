package online.ramongp.labcontrol.utils.lan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

@Service
public class LanUtils {
    @Autowired
    private ArpUtils arpUtils;

    private final static int TIMEOUT = 1500;
    private final static String SUBNET = "192.168.1.";

    // ipAddress -> macAddress
    private Map<String, String> devices;

    public LanUtils() {
        this.devices = new HashMap<>();
   }

    public void pingAllDevices() {
        arpUtils.clearArpCache();
        devices.clear();

        for (int i = 1; i <= 10; i++) {
            String ipAddress = SUBNET + i;

            if (pingDevice(ipAddress)) {
                devices.put(ipAddress, arpUtils.getMacAddressByIpAddress(ipAddress));
            }
        }
    }

    public String getDeviceMacAddressByIpAddress(String ipAddress) {
        arpUtils.clearArpCache();

        if (!pingDevice(ipAddress)) {
            return null;
        }

        return arpUtils.getMacAddressByIpAddress(ipAddress);
    }

    public String getDeviceIpAddressByMacAddress(String macAddress, boolean pingAllDevices) {
        arpUtils.clearArpCache();

        if (pingAllDevices) {
            pingAllDevices();
        }

        for (Map.Entry<String, String> entry : devices.entrySet()) {
            if (entry.getValue().equals(macAddress)) {
                pingDevice(entry.getKey());

                String mac = arpUtils.getMacAddressByIpAddress(entry.getKey());

                if (mac.equals(macAddress)) {
                    return entry.getKey();
                } else if (pingAllDevices) {
                    getDeviceIpAddressByMacAddress(mac, true);
                }
            }
        }

        return null;
    }

    public boolean pingDevice(String ipAddress) {
        try {
            InetAddress address  = InetAddress.getByName(ipAddress);
            return address.isReachable(TIMEOUT);
        } catch (Exception e) {
            return false;
        }
    }

    public Map<String, String> getDevices() {
        return devices;
    }
}
