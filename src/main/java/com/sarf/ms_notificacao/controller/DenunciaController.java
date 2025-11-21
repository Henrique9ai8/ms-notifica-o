package com.sarf.ms_notificacao.controller;

import com.sarf.msnotificacao.model.Denuncia;
import com.sarf.msnotificacao.model.StatusDenuncia;
import com.sarf.msnotificacao.service.DenunciaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/denuncias")
@CrossOrigin(origins = "*") // Permite chamadas do frontend
public class DenunciaController {

    @Autowired
    private DenunciaService service;

    // POST - Criar nova denúncia
    @PostMapping
    public ResponseEntity<Denuncia> criarDenuncia(@Valid @RequestBody Denuncia denuncia) {
        Denuncia novaDenuncia = service.criarDenuncia(denuncia);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaDenuncia);
    }

    // GET - Listar todas as denúncias
    @GetMapping
    public ResponseEntity<List<Denuncia>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    // GET - Buscar por CPF da vítima
    @GetMapping("/vitima/{cpf}")
    public ResponseEntity<List<Denuncia>> buscarPorVitima(@PathVariable String cpf) {
        return ResponseEntity.ok(service.buscarPorVitima(cpf));
    }

    // GET - Buscar por chave Pix do golpista
    @GetMapping("/golpista/{chavePix}")
    public ResponseEntity<List<Denuncia>> buscarPorGolpista(@PathVariable String chavePix) {
        return ResponseEntity.ok(service.buscarPorGolpista(chavePix));
    }

    // GET - Buscar por status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Denuncia>> buscarPorStatus(@PathVariable StatusDenuncia status) {
        return ResponseEntity.ok(service.buscarPorStatus(status));
    }

    // PUT - Atualizar status
    @PutMapping("/{id}/status")
    public ResponseEntity<Denuncia> atualizarStatus(
            @PathVariable Long id, 
            @RequestParam StatusDenuncia status) {
        Denuncia atualizada = service.atualizarStatus(id, status);
        return ResponseEntity.ok(atualizada);
    }

    // GET - Contar denúncias pendentes
    @GetMapping("/pendentes/contar")
    public ResponseEntity<Long> contarPendentes() {
        return ResponseEntity.ok(service.contarPendentes());
    }
}