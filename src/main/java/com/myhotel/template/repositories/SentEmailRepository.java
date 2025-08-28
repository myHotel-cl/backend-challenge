package com.myhotel.template.repositories;

import com.myhotel.template.entities.SentEmail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SentEmailRepository extends JpaRepository<SentEmail, Long> {
    List<SentEmail> findAllBySurveyIdIn(List<Long> surveyIds);
}
