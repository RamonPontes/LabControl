package online.ramongp.labcontrol.controller;

import online.ramongp.labcontrol.dto.RegisterComputerDTO;
import online.ramongp.labcontrol.model.Computer;
import online.ramongp.labcontrol.service.ComputerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/computer")
public class ComputerController {
    @Autowired
    private ComputerService computerService;

    @PostMapping
    public ResponseEntity<Computer> registerComputer(
            @RequestBody RegisterComputerDTO body
    ) {
        return ResponseEntity.ok(
                computerService.registerComputer(body)
        );
    }

    @GetMapping
    public ResponseEntity<List<Computer>> getComputer() {
        return ResponseEntity.ok(
                computerService.getAllComputers()
        );
    }
}
