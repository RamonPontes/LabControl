package online.ramongp.labcontrol.utils.lan;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


// Windows
@Service
public class ArpUtils {
    public String getMacAddressByIpAddress(String ipAddress) {
        try {
            Process process = Runtime.getRuntime().exec("arp -a " + ipAddress);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.startsWith(ipAddress)) {
                    String[] parts = line.split("\\s+");

                    if (parts.length >= 2) {
                        return parts[1];
                    }
                }
            }

            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void clearArpCache() {
        try {
            Runtime.getRuntime().exec("arp -d *");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
