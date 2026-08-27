package com.gmi.crm.dto;

import java.time.LocalDate;
import java.util.List;

public record ProjectRequestDTO(
        Long id,
        String projectName,        // <--- TAMBAHKAN INI DI SINI, BOS!
        String namaPerusahaan,
        String salesEngineer,
        String divisi,
        String clientName,
        String subDivisi,
        String pic,
        Double nilaiQuotation,
        String phase,
        String salesName,
        String statusInquiry,
        String statusLabel,
        Integer progress,
        String closureStatus,

        // Field Tanggal & Sales Activity
        LocalDate tanggalInquiry,
        LocalDate tanggalVisit,
        String jamVisit,
        String lokasi,
        String jenisAktivitas,
        String goalTujuan,

        Boolean reqDrawing,
        Boolean reqSamplePart,
        Boolean reqTrial,
        Boolean reqTestDev,
        Boolean reqCompetitor,
        Boolean reqOther,
        String otherDetails,
        String notesReq,

        LocalDate tanggalReq,
        LocalDate tanggalKirim,
        LocalDate tanggalPO,
        String noDO,
        LocalDate deliveryDate,
        String nomorQuotation,
        String nomorPO,
        String projectCode,
        String lostNotes,

        List<ActivityLogDTO> activityLogs
) {}