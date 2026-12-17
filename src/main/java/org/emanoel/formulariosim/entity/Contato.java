package org.emanoel.formulariosim.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name ="contatos")
@Getter
@Setter
@NoArgsConstructor

public class Contato {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        int id;
        String nome;
        String telefone;

}
