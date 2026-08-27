package com.gmi.crm.service;

import com.gmi.crm.dto.ProjectRequestDTO;
import com.gmi.crm.entity.ActivityLog;
import com.gmi.crm.entity.Project;
import com.gmi.crm.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    @Transactional
    public Project saveOrUpdateProject(ProjectRequestDTO dto) {
        Project project;

        if (dto.id() != null && projectRepository.existsById(dto.id())) {
            project = projectRepository.findById(dto.id()).get();
        } else {
            project = new Project();
        }


        // Mapping Data Utama & Standarisasi Phase/Progress
        String finalClientName = dto.namaPerusahaan() != null ? dto.namaPerusahaan() : dto.clientName();
        project.setClientName(finalClientName);
        project.setProjectName(dto.divisi() + " - " + dto.subDivisi() + " - " + finalClientName);

        String finalSalesName = dto.salesEngineer() != null ? dto.salesEngineer() : dto.salesName();
        project.setSalesName(finalSalesName);

        project.setDivisi(dto.divisi());
        project.setSubDivisi(dto.subDivisi());
        project.setPic(dto.pic());
        project.setNilaiQuotation(dto.nilaiQuotation() != null ? BigDecimal.valueOf(dto.nilaiQuotation()) : null);

        project.setPhase(dto.phase() != null ? dto.phase() : "INQUIRY");
        project.setProgress(dto.progress() != null ? dto.progress() : 10);
        project.setStatusLabel(dto.statusLabel());
        project.setClosureStatus(dto.closureStatus());
        project.setStatusInquiry(dto.statusInquiry());

        // Mapping Field Step Form
        project.setTanggalInquiry(dto.tanggalInquiry() != null ? dto.tanggalInquiry() : LocalDate.now());
        project.setTanggalVisit(dto.tanggalVisit());
        project.setJamVisit(dto.jamVisit());
        project.setLokasi(dto.lokasi());
        project.setJenisAktivitas(dto.jenisAktivitas());
        project.setGoalTujuan(dto.goalTujuan());
        project.setNoDO(dto.noDO());

        project.setReqDrawing(dto.reqDrawing());
        project.setReqSamplePart(dto.reqSamplePart());
        project.setReqTrial(dto.reqTrial());
        project.setReqTestDev(dto.reqTestDev());
        project.setReqCompetitor(dto.reqCompetitor());
        project.setReqOther(dto.reqOther());
        project.setOtherDetails(dto.otherDetails());
        project.setNotesReq(dto.notesReq());

        project.setTanggalReq(dto.tanggalReq());
        project.setTanggalKirim(dto.tanggalKirim());
        project.setTanggalPO(dto.tanggalPO());
        project.setDeliveryDate(dto.deliveryDate());
        project.setNomorQuotation(dto.nomorQuotation());
        project.setNomorPO(dto.nomorPO());
        project.setProjectCode(dto.projectCode());
        project.setLostNotes(dto.lostNotes());
        project.setLastUpdated(LocalDate.now());

        // Sinkronisasi Activity Logs secara unik (Mencegah Note Double)
        if (dto.activityLogs() != null && !dto.activityLogs().isEmpty()) {
            dto.activityLogs().forEach(logDto -> {
                boolean exists = project.getActivityLogs().stream()
                        .anyMatch(l -> l.getPhase().equalsIgnoreCase(logDto.phase()) && l.getNote().equalsIgnoreCase(logDto.note()));

                if (!exists) {
                    ActivityLog log = ActivityLog.builder()
                            .phase(logDto.phase())
                            .note(logDto.note())
                            .date(logDto.date() != null ? logDto.date() : LocalDate.now())
                            .build();
                    project.addActivityLog(log);
                }
            });
        }

        return projectRepository.save(project);
    }

    // Method Delete Project (Ditempatkan di luar saveOrUpdateProject)
    public boolean deleteProject(Long id) {
        if (projectRepository.existsById(id)) {
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}