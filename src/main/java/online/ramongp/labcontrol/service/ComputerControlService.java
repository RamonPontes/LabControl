package online.ramongp.labcontrol.service;

import com.jcraft.jsch.JSchException;
import online.ramongp.labcontrol.model.Computer;
import online.ramongp.labcontrol.repository.ComputerRepository;
import online.ramongp.labcontrol.utils.LanUtils;
import online.ramongp.labcontrol.utils.SshUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComputerControlService {
    @Autowired
    private SshUtils sshUtils;

    @Autowired
    private ComputerRepository computerRepository;

    @Autowired
    private LanUtils lanUtils;

    public boolean sshConnect(Long computerId) {
        Computer computer = computerRepository.findById(computerId)
                .orElseThrow(() -> new RuntimeException("computer not found"));

        String ipAddress = lanUtils.getDeviceIpAddressByMacAddress(computer.getMacAddress());
        if (ipAddress == null) {
            return false;
        }

        if (sshUtils.connect(ipAddress)) {
            lanUtils.setDeviceConnected(ipAddress, true);
            return true;
        } else {
            return false;
        }
    }

    public void sshDisconnect(Long computerId) {
        Computer computer = computerRepository.findById(computerId)
                .orElseThrow(() -> new RuntimeException("computer not found"));

        String ipAddress = lanUtils.getDeviceIpAddressByMacAddress(computer.getMacAddress());
        if (ipAddress == null) {
            return;
        }
        lanUtils.setDeviceConnected(ipAddress, false);

        sshUtils.disconnect(ipAddress);
    }
}
