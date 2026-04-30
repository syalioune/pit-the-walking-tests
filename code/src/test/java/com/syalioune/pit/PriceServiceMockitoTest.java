package com.syalioune.pit;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/**
 * The Mockito ambush.
 *
 * <p>The {@code _BEFORE_} test looks fine and gives 100% coverage on
 * {@link PriceService#priceFor(String)}. PIT's {@code VOID_METHOD_CALLS}
 * mutator removes the {@code auditLogger.log(...)} call entirely — and the
 * test still passes. Mutant SURVIVES.</p>
 *
 * <p>Remove {@code @Disabled} from the {@code _AFTER_} test: it adds the
 * missing {@code verify(...)}. The mutant now dies. Mutant KILLED.</p>
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("PriceService — the Mockito ambush")
class PriceServiceMockitoTest {

    @Mock PriceRepository repository;
    @Mock AuditLogger auditLogger;
    @InjectMocks PriceService service;

    @Test
    @DisplayName("BEFORE — 100% coverage, VOID_METHOD_CALLS survives")
    void priceFor_BEFORE_returnsRepositoryPrice() {
        when(repository.findPriceCents("SKU-1")).thenReturn(4_200);

        int result = service.priceFor("SKU-1");

        assertEquals(4_200, result);
        // Notice: no verify(auditLogger). PIT will gleefully remove the
        // log call from the SUT and this test will keep passing.
    }

    @Disabled("remove @Disabled to kill VOID_METHOD_CALLS")
    @Test
    @DisplayName("AFTER — verify(auditLogger) kills VOID_METHOD_CALLS")
    void priceFor_AFTER_returnsPriceAndAudits() {
        when(repository.findPriceCents("SKU-1")).thenReturn(4_200);

        int result = service.priceFor("SKU-1");

        assertEquals(4_200, result);
        verify(auditLogger).log(contains("SKU-1"));
        verify(auditLogger).log(contains("4200"));
        verifyNoMoreInteractions(auditLogger);
    }
}
