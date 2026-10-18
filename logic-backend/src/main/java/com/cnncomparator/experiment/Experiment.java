package com.cnncomparator.experiment;

import com.cnncomparator.config.CalibrationBinListConverter;
import com.cnncomparator.config.DoubleListConverter;
import com.cnncomparator.config.IntMatrixConverter;
import com.cnncomparator.config.SampleGradCamListConverter;
import com.cnncomparator.dto.CalibrationBin;
import com.cnncomparator.dto.SampleGradCam;
import com.cnncomparator.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "experiments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experiment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String model;
    private String dataset;
    private int epochs;
    private int batchSize;
    private double learningRate;

    @Convert(converter = DoubleListConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<Double> trainLossPerEpoch;

    @Convert(converter = DoubleListConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<Double> valLossPerEpoch;

    @Convert(converter = DoubleListConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<Double> trainAccuracyPerEpoch;

    @Convert(converter = DoubleListConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<Double> valAccuracyPerEpoch;

    private double testLoss;
    private double testAccuracy;
    private double trainingTimeSeconds;

    @Convert(converter = IntMatrixConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<List<Integer>> confusionMatrix;

    @Column(length = 1000)
    private String note;

    private String modelId;

    // Always UTC (see ExperimentService.createExperiment); converted to an Instant in the DTOs.
    private LocalDateTime createdAt;

    @Convert(converter = SampleGradCamListConverter.class)
    @Column(columnDefinition = "MEDIUMTEXT")
    private List<SampleGradCam> sampleGradcams;

    // boxed (not primitive) so adding this column to an existing table doesn't
    // require backfilling a NOT NULL default for experiments created before this field existed
    private Long paramCount;
    private Long modelSizeBytes;
    private Double inferenceLatencyMs;
    private Double trainingThroughputImagesPerSec;

    @Convert(converter = CalibrationBinListConverter.class)
    @Column(columnDefinition = "TEXT")
    private List<CalibrationBin> calibrationCurve;
}
