package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.io.CsvFormatException;
import com.carlcard.simulator.io.CcsvTransactionLoader;
import com.carlcard.simulator.model.Transaction;
import com.carlcard.simulator.model.TransactionCategory;

public class CsvTransactionLoaderTest {

    @Test
    public void testValidCsvLoad() throws Exception {
        String path = Paths.get("test", "data", "valid.csv").toString();
        CsvTransactionLoader loader = new CsvTransactionLoader();

        List<Transaction> list = loader.load(path);

        assertEquals(1, list.size(), "Should load exactly one transaction");

        Transaction t = list.get(0);

        assertEquals("2025-01-10", t.getDate().toString());
        assertEquals(100.0, t.getAmount());
        assertEquals(TransactionCategory.GROCERIES.name(), t.getCategory());
    }

    @Test
    public void testMalformedCsvThrowsException() throws Exception {
        String path = Paths.get("test", "data", "malformed.csv").toString();
        CsvTransactionLoader loader = new CsvTransactionLoader();

        assertThrows(CsvFormatException.class, () -> loader.load(path));
    }
}