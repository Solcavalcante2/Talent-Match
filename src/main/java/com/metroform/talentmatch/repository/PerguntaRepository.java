// repository/PerguntaRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Pergunta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerguntaRepository extends JpaRepository<Pergunta, Long> {
}
