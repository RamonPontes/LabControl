package online.ramongp.labcontrol.service;

import online.ramongp.labcontrol.model.LanDevice;
import online.ramongp.labcontrol.utils.LanUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NetworkService {
    @Autowired
    private LanUtils lanUtils;

    public @Nullable List<LanDevice> getAllLanDevices() {
        lanUtils.pingAllDevices();

        return lanUtils.getDevices();
    }
}
