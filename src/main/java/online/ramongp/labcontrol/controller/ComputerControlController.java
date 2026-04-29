package online.ramongp.labcontrol.controller;

import com.jcraft.jsch.JSchException;
import online.ramongp.labcontrol.service.ComputerControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/computer/{computerId}")
public class ComputerControlController {
    @Autowired
    ComputerControlService computerControlService;

    @PostMapping("/sshConnect")
    public ResponseEntity<?> sshConnect(@PathVariable Long computerId){
        if (!computerControlService.sshConnect(computerId)) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok().build();
    }

    @PostMapping("/shhDisconnect")
    public ResponseEntity<?> shhDisconnect(@PathVariable Long computerId){
        computerControlService.sshDisconnect(computerId);
        return ResponseEntity.ok().build();
    }
}
