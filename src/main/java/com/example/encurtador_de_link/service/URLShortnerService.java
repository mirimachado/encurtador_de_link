package com.example.encurtador_de_link.service;

import com.example.encurtador_de_link.dto.URLShortnerRequestDTO;
import com.example.encurtador_de_link.model.URLShortnerEntity;
import com.example.encurtador_de_link.repository.URLShortnerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;


@Service
public class URLShortnerService {

    private static final String BASE_URL = "https://shortmiri.ly/";
    private static long counter = 1;
    private static Map<String, String> urlMap = new HashMap<>();
    private static Map<String, String> reverseMap = new HashMap<>();


    @Autowired
    private URLShortnerRepository repository;

    public ResponseEntity getURLShortnerEntities(){
        List<URLShortnerEntity> auditLogs = repository.findAll();
        return ResponseEntity.ok(auditLogs);
    }
    @Transactional
    public ResponseEntity createURLShortnerEntity(URLShortnerRequestDTO data){
        URLShortnerEntity url = URLShortnerEntity.builder()

                .urlName(data.urlName())
                .createdAt(LocalDate.now())
                .description(data.description())
                .shortUrl(shortenUrl(data.longUrl()))
                // .shortUrl(data.short_url())
                .longUrl(data.longUrl())
                .build();


        repository.save(url);
        return ResponseEntity.ok("URL criada com sucesso.");

    }

    @Transactional
    public ResponseEntity<?> updateURLShortnerEntity(URLShortnerRequestDTO data) {
        Optional<URLShortnerEntity> url = repository.findById(data.id());

        url.ifPresent(existingUrl -> {

            existingUrl.setUrlName(data.urlName());
            existingUrl.setDescription(data.description());
            existingUrl.setUpdatedAt(LocalDate.now());

            repository.save(existingUrl);
        });

        if (url.isPresent()) {
            return ResponseEntity.ok("URL atualizado com sucesso.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("URL com id " + data.id() + " não encontrado.");
        }
    }

    @Transactional
    public ResponseEntity deleteURLShortnerEntity(long id){
        Optional<URLShortnerEntity> url = repository.findById(id);
        if (url.isPresent()) {
            repository.delete(url.get());
            return ResponseEntity.ok("URL deletado com sucesso.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("URL com id " + id + " não encontrado.");
        }

    }

    private static String encodeBase62(long number) {
        final String characters = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        while(number > 0) {
            sb.append(characters.charAt((int) (number % characters.length())));
            number /= characters.length();
        }
        return sb.reverse().toString();
    }


    public static String shortenUrl(String longUrl) {
        if (reverseMap.containsKey(longUrl)) {
            return reverseMap.get(longUrl);
        }
        String shortKey = encodeBase62(counter);
        counter++;
        urlMap.put(shortKey, longUrl);
        reverseMap.put(longUrl, shortKey);
        return BASE_URL + shortKey;
    }
}