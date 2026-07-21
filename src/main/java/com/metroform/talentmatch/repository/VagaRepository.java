// repository/VagaRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
}
