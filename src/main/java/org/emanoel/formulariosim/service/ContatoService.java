package org.emanoel.formulariosim.service;

import org.emanoel.formulariosim.entity.Contato;
import org.emanoel.formulariosim.repository.ContatoRepository;
import org.springframework.stereotype.Service;

@Service
public class ContatoService {
    private final ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository){

        this.contatoRepository = contatoRepository;
    }
    public Contato salvar(Contato contato){
           return contatoRepository.save(contato);
    }
}
