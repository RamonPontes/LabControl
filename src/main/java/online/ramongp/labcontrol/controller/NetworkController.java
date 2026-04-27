package online.ramongp.labcontrol.controller;

import jakarta.servlet.http.HttpServletRequest;
import online.ramongp.labcontrol.model.LanDevice;
import online.ramongp.labcontrol.service.NetworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/network")
public class NetworkController {
    @Autowired
    private NetworkService networkService;

    @GetMapping
    public ResponseEntity<List<LanDevice>> getAllLanDevices(HttpServletRequest request) throws IOException {
        return ResponseEntity.ok(
                networkService.getAllLanDevices()
        );
    }
}
