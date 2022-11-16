package controller;

import DTO.SizeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.SizeService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/sizes")
public class SizeController {

    @Autowired
    private SizeService sizeService;

    @GetMapping()
    public ResponseEntity<List<SizeDTO>> getSizes( ) {
        List<SizeDTO> sizeDTOs = sizeService.getAllSize().stream().map(SizeDTO::mapSizeDTO).collect(Collectors.toList());
        return new ResponseEntity<>(sizeDTOs, HttpStatus.OK);
    }

}

