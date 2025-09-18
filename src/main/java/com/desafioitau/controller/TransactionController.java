package com.desafioitau.controller;

import com.desafioitau.dto.StatisticDto;
import com.desafioitau.dto.TransactionDto;
import com.desafioitau.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.logging.Logger;

@Controller
public class TransactionController {

    @Autowired
    private TransactionService transactionService;
    private Logger logger = Logger.getLogger(TransactionController.class.getName());

    @PostMapping(path = "/transacao", consumes = "application/json")
    public ResponseEntity<Void> transacao(@RequestBody @Valid TransactionDto transactionDto) {
        logger.info("POST /transacao");
        transactionService.save(transactionDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/transacao")
    public ResponseEntity<Void> delete() {
        logger.info("DELETE /transacao");
        transactionService.clear();
        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "/estatistica", consumes = "application/json", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<StatisticDto> estatistica() {
        logger.info("GET /estatistica");
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(transactionService.getStatistic());
    }
}
