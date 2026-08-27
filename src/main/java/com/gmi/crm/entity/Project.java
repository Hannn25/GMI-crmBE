package com.gmi.crm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;
    private String clientName;
    private String salesName;
    private String divisi;
    private String subDivisi;
    private String pic;

    private BigDecimal nilaiQuotation;
    private String phase;         // Menerima phase baku dari frontend (INQUIRY, QUOTATION, PO, dll)
    private String statusLabel;
    private Integer progress;     // Menerima progress baku dari frontend
    private String closureStatus;
    private String statusInquiry;

    // Tanggal & Sales Activity Fields
    private LocalDate tanggalInquiry;
    private LocalDate tanggalVisit;
    private String jamVisit;
    private String lokasi;
    private String jenisAktivitas;
    private String goalTujuan;

    private Boolean reqDrawing;
    private Boolean reqSamplePart;
    private Boolean reqTrial;
    private Boolean reqTestDev;
    private Boolean reqCompetitor;
    private Boolean reqOther;
    private String otherDetails;
    private String notesReq;

    private LocalDate tanggalReq;
    private LocalDate tanggalKirim;
    private LocalDate tanggalPO;
    private String noDO;
    private LocalDate deliveryDate;

    private String nomorQuotation;
    private String nomorPO;
    private String projectCode;
    private String lostNotes;
    private LocalDate lastUpdated;

    // JANGAN PASANG @JsonIgnore DI SINI, BIAR DATA LOG BISA KETARIK KE FRONTEND
    @Builder.Default
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ActivityLog> activityLogs = new ArrayList<>();

    public void addActivityLog(ActivityLog log) {
        activityLogs.add(log);
        log.setProject(this);
    }
}