package com.mballem.tarefas.web.controller;

import com.mballem.internal.entity.Contato;
import com.mballem.internal.service.ContatoService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tarefas/contatos")
public class ContatoController {

    private ContatoService service;

    public ContatoController(ContatoService service){
        this.service = service;
    }

    // EXERCICIO 1
    @PostMapping
    public Object create(@RequestBody Contato contato) {
        Contato contato1 = service.save(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(contato1);
    }

    // EXERCICIO 2
    @GetMapping("/{id}")
    public Object getContatoById(@PathVariable Long id) {
        Contato contato = service.getById(id);
        return ResponseEntity.ok(contato);
    }

    // EXERCICIO 3
    @GetMapping("/nome/{nome}")
    public Object getContatoByNome(@PathVariable String nome) {
        Contato contato = service.getContatoByNome(nome);
        return ResponseEntity.ok(contato);
    }

    // EXERCICIO 4
    @GetMapping
    public Object getQuantidadeDeContatos() {

        return ResponseEntity.ok(service.getAll());
    }

    // EXERCICIO 5
    @GetMapping("/data")
    public ResponseEntity<List<Contato>> getContatosByDataNascimento(@PathParam("data") LocalDate data) {
        List<Contato> contato = service.getByDataNascimento(data);
        return ResponseEntity.ok(contato);
    }

    // EXERCICIO 6
    @PatchMapping("/atualizar/{id}")
    public Object updateContatoById(@PathVariable Long id, @RequestBody Contato contato) {
        Contato contatoAtualizado = service.update(id, contato);
        return ResponseEntity.ok(contatoAtualizado);
    }

    // EXERCICIO 7
    @DeleteMapping("deletar")
    public Object deleteById(@PathParam("id") Long id) {

        return ResponseEntity.ok(service.delete(id));
    }
}
