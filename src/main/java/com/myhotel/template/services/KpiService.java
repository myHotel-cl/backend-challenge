package com.myhotel.template.services;

import com.myhotel.template.exceptions.KpiServiceException;
import com.myhotel.template.models.WeightedKpiResult;
import com.myhotel.template.projections.SurveyScoreGroupProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Service
public class KpiService {

    private static final Logger log = LoggerFactory.getLogger(KpiService.class);

    private final SurveyResultRepository repository;

    public KpiService(SurveyResultRepository repository){
        this.repository = repository;
    }

    /**
     * Obtiene el promedio ponderado de las puntuaciones de todos los hoteles.
     */
    public List<WeightedKpiResult<String, Double>> getWeightedAverageScore() {
        List<SurveyScoreGroupProjection> groupedScores;
        try {
            groupedScores = repository.findGroupedScoreData();
        } catch (Exception e) {
            log.error("Failed to fetch survey scores from DB", e);
            throw new KpiServiceException("Error fetching survey scores", e);
        }

        if (groupedScores == null || groupedScores.isEmpty()) {
            log.warn("No survey scores found");
            return List.of();
        }
        Map<Long, List<SurveyScoreGroupProjection>> groupedByHotel = groupByHotel(groupedScores);

        return groupedByHotel.values().stream()
                .map(projectionList -> calculateWeightedAverage(
                        projectionList.stream()
                                .map(SurveyScoreGroupProjection::getHotelName)
                                .findAny()
                                .orElseThrow(() -> new IllegalStateException("Hotel name missing in projection")),
                        projectionList))
                .toList();
    }

    private Map<Long, List<SurveyScoreGroupProjection>> groupByHotel(List<SurveyScoreGroupProjection> groupedScores) {
        return groupedScores.stream()
                .collect(Collectors.groupingBy(SurveyScoreGroupProjection::getHotelId));
    }

    /**
     * Calcula el promedio ponderado de las puntuaciones para un hotel dado, utilizando la fórmula:
     *
     * <pre>
     *     weightedAverage = (Σ (score * count)) / Σ count
     * </pre>
     *
     * Donde:
     * - `score` es la puntuación dada por los huéspedes.
     * - `count` es la cantidad de veces que se dio esa puntuación.
     *
     * Este método suma los productos de cada puntuación por su frecuencia (numerador) y los divide
     * por la suma total de frecuencias (denominador).
     *
     * @param hotelName nombre del hotel
     * @param projectionList lista de proyecciones con score y cantidad para ese hotel
     * @return un DTO con el hotel y su promedio ponderado
     */
    private WeightedKpiResult<String, Double> calculateWeightedAverage(String hotelName, List<SurveyScoreGroupProjection> projectionList) {
        double numerator = projectionList.stream()
                .mapToDouble(SurveyScoreGroupProjection::weightedScore)
                .sum();

        double denominator = projectionList.stream()
                .map(row -> Optional.ofNullable(row.getScoreCount()).orElse(SurveyScoreGroupProjection.DEFAULT_VAL))
                .mapToDouble(Long::doubleValue)
                .sum();


        double weightedAvg = denominator == 0 ? 0.0 : numerator / denominator;

        return new WeightedKpiResult<>(hotelName, weightedAvg);
    }
}
