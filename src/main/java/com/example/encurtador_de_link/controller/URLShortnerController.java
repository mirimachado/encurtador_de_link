package com.example.encurtador_de_link.controller;

import com.example.encurtador_de_link.dto.URLShortnerRequestDTO;
import com.example.encurtador_de_link.service.URLShortnerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/url-shortner")
public class URLShortnerController {

    @Autowired
    private URLShortnerService urlShortnerService;

    @GetMapping
    public ResponseEntity getURLShortnerEntity(){
        return urlShortnerService.getURLShortnerEntities();

    }

    @PostMapping
    public ResponseEntity createURLShortnerEntity(@RequestBody @Valid URLShortnerRequestDTO data) {
        return urlShortnerService.createURLShortnerEntity(data);
    }

    @PutMapping()
    public ResponseEntity updateURLShortnerEntity(@RequestBody @Valid URLShortnerRequestDTO data) {
        return urlShortnerService.updateURLShortnerEntity(data);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteURLShortnerEntity(@PathVariable Long id) {
        return urlShortnerService.deleteURLShortnerEntity(id);
    }


}
