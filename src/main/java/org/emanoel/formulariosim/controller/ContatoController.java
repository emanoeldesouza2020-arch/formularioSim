package org.emanoel.formulariosim.controller;

import org.emanoel.formulariosim.service.ContatoService;
import org.emanoel.formulariosim.entity.Contato;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/contatos")
public class ContatoController {
    private  final ContatoService contatoService;
     public ContatoController (ContatoService contatoService){
        this.contatoService = contatoService;
    }
    @PostMapping
    public Contato criar(@RequestBody Contato contato){
         return contatoService.salvar(contato);
    }
}
