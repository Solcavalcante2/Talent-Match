// repository/QuestionarioRepository.java
package com.metroform.talentmatch.repository;

import com.metroform.talentmatch.model.Questionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionarioRepository extends JpaRepository<Questionario, Long> {
}