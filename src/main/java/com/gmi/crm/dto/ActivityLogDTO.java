package com.gmi.crm.dto;

import java.time.LocalDate;

public record ActivityLogDTO(
        String phase,
        String note,
        LocalDate date
) {}