package com.syalioune.pit;

import java.util.Objects;

public class PriceService {

    private final PriceRepository repository;
    private final AuditLogger auditLogger;

    public PriceService(PriceRepository repository, AuditLogger auditLogger) {
        this.repository = Objects.requireNonNull(repository);
        this.auditLogger = Objects.requireNonNull(auditLogger);
    }

    public int priceFor(String sku) {
        int price = repository.findPriceCents(sku);
        auditLogger.log("price.lookup sku=" + sku + " cents=" + price);
        return price;
    }
}
