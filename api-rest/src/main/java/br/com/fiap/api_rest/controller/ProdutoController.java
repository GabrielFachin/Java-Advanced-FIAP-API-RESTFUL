package br.com.fiap.api_rest.controller;

import br.com.fiap.api_rest.model.Produto;
import br.com.fiap.api_rest.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> createProdutoId(@RequestBody Produto produto){
        Produto produtoSalvo = produtoService.create(produto);
        return new ResponseEntity<>(produtoSalvo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> readProduto(@PathVariable UUID id){
        Produto produto = produtoService.read(id);
        if (produto == null){
            return new ResponseEntity<>(produto,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(produto,HttpStatus.OK);
    }

}
