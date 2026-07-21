// repository/CandidatoRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidatoRepository extends JpaRepository<Candidato, Long> {
}