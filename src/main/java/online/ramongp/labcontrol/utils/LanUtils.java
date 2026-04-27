package online.ramongp.labcontrol.utils;

import online.ramongp.labcontrol.model.Computer;
import online.ramongp.labcontrol.model.LanDevice;
import online.ramongp.labcontrol.repository.ComputerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@Service
public class LanUtils {
    @Autowired
    private ArpUtils arpUtils;

    private final static int TIMEOUT = 1500;
    private final static String SUBNET = "192.168.1.";
    private final static int SSH_PORT = 8022;

    // ipAddress -> macAddress
    private Map<String, LanDevice> devices;
    @Autowired
    private ComputerRepository computerRepository;

    public LanUtils() {
        this.devices = new HashMap<>();
   }

    public void pingAllDevices() {
        arpUtils.clearArpCache();
        devices.clear();

        try {
            ExecutorService executor = Executors.newFixedThreadPool(255);

            for (int i = 1; i <= 255; i++) {
                int finalI = i;

                executor.submit(() -> {
                    String ipAddress = SUBNET + finalI;

                    if (pingDevice(ipAddress)) {
                        String macAddress = arpUtils.getMacAddressByIpAddress(ipAddress);
                        Optional<Computer> computer = computerRepository.findByMacAddress(macAddress);

                        devices.put(ipAddress, new LanDevice(
                                ipAddress,
                                macAddress,
                                computer.isPresent(),
                                verifySshEnabled(ipAddress),
                                computer.map(Computer::getName).orElse(null)
                        ));
                    }
                });
            }

            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (Exception e) {
            e.printStackTrace();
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

        for (Map.Entry<String, LanDevice> entry : devices.entrySet()) {
            if (entry.getValue().getMacAddress().equals(macAddress)) {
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

    public List<LanDevice> getDevices() {
        return new ArrayList<>(devices.values());
    }

    public boolean verifySshEnabled(String ipAddress) {
        try (Socket socket = new Socket()) {
            socket.connect(new java.net.InetSocketAddress(ipAddress, SSH_PORT), TIMEOUT);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
