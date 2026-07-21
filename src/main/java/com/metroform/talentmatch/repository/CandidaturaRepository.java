// repository/CandidaturaRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    List<Candidatura> findByVagaIdOrderByPontuacaoFinalDesc(Long vagaId);
}