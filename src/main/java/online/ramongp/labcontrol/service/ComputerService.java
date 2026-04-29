package online.ramongp.labcontrol.service;

import online.ramongp.labcontrol.dto.RegisterComputerDTO;
import online.ramongp.labcontrol.model.Computer;
import online.ramongp.labcontrol.repository.ComputerRepository;
import online.ramongp.labcontrol.utils.LanUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComputerService {
    @Autowired
    private ComputerRepository computerRepository;

    @Autowired
    private LanUtils lanUtils;

    public @Nullable Computer registerComputer(RegisterComputerDTO body) {
        if (body.getIpAddress() != null) {
            String macAddress = lanUtils.getDeviceMacAddressByIpAddress(body.getIpAddress());

            if (macAddress != null) {
                if (computerRepository.findByMacAddress(macAddress).isPresent()) {
                    return null; // Já existe um computador registrado com esse MAC
                }

                Computer computer = new Computer(
                       macAddress,
                        body.getName()
                );

                return computerRepository.save(computer);
            } else {
                return null; // Sem nenhum dispositivo encontrado com o IP fornecido
            }
        } else if (body.getMacAddress() != null) {
            String ipAddress = lanUtils.getDeviceIpAddressByMacAddress(body.getMacAddress());

            if (ipAddress != null) {
                if (computerRepository.findByMacAddress(body.getMacAddress()).isPresent()) {
                    return null; // Já existe um computador registrado com esse MAC
                }

                Computer computer = new Computer(
                        body.getMacAddress(),
                        body.getName()
                );

                return computerRepository.save(computer);
            } else {
                return null; // Sem nenhum dispositivo encontrado com o MAC fornecido
            }
        } else {
            return null; // Deve fornecer pelo menos um dos campos (IP ou MAC) para registrar o computador
        }
    }

    public @Nullable List<Computer> getAllComputers() {
        List<Computer> computers = computerRepository.findAll();

        for (Computer computer : computers) {
            computer.setOnline(lanUtils.getDeviceIpAddressByMacAddress(computer.getMacAddress()) != null);
        }

        return computers;
    }
}
