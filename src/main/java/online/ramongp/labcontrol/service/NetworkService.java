package online.ramongp.labcontrol.service;

import online.ramongp.labcontrol.utils.lan.LanUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class NetworkService {
    @Autowired
    private LanUtils lanUtils;

    public @Nullable Map<String, String> getAllLanDevices() {
        lanUtils.pingAllDevices();

        return lanUtils.getDevices();
    }
}
