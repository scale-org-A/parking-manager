package com.example.parkingmanager.application.usecase;

import com.example.parkingmanager.application.gateway.input.RevenueQuery;
import com.example.parkingmanager.application.dto.RevenueFilter;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

@Component
public class RevenueMapper {

    public RevenueQuery defaultQuery() {
        Instant from = LocalDate.now(ZoneOffset.UTC)
                .atStartOfDay()
                .toInstant(ZoneOffset.UTC);

        Instant to = LocalDate.now(ZoneOffset.UTC)
                .plusDays(1)
                .atStartOfDay()
                .toInstant(ZoneOffset.UTC);

        return new RevenueQuery(null, from, to);
    }

    public RevenueQuery toQuery(RevenueFilter filter) {
        Instant from = LocalDate.parse(filter.date())
                .atStartOfDay()
                .toInstant(ZoneOffset.UTC);

        Instant to = LocalDate.parse(filter.date())
                .plusDays(1)
                .atStartOfDay()
                .toInstant(ZoneOffset.UTC);

        return new RevenueQuery(filter.sector(), from, to);
    }
}