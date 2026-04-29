package com.pos.sales.application;

import com.pos.sales.application.port.in.ReceiveSaleUseCase;
import com.pos.sales.application.port.out.SaleRepositoryPort;

/**
 * Application service for receiving POS sales.
 * Implements the use case logic using dependency inversion through ports.
 */
public class ReceiveSaleService implements ReceiveSaleUseCase {

    private final SaleRepositoryPort saleRepositoryPort;

    public ReceiveSaleService(SaleRepositoryPort saleRepositoryPort) {
        this.saleRepositoryPort = saleRepositoryPort;
    }

    // TODO: Implement the receive sale logic
}