package controller;

import DTO.EraDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.EraService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/eras")
public class EraController {

    @Autowired
    private EraService eraService;

    @GetMapping()
    public ResponseEntity<List<EraDTO>> getEras( ) {
        List<EraDTO> eraDTOs = eraService.getAllEra().stream().map(EraDTO::mapSizeDTO).collect(Collectors.toList());
        return new ResponseEntity<>(eraDTOs, HttpStatus.OK);
    }

}
