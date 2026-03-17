package com.exemplo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome obrigatório")
    private String nome;

    @Email(message = "Email inválido")
    @NotBlank
    private String email;

    @NotBlank(message = "Telefone obrigatório")
    private String telefone;

    @NotBlank(message = "Cidade obrigatória")
    private String cidade;
}
🗄️ 4. Criar o Repository
package com.exemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exemplo.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
