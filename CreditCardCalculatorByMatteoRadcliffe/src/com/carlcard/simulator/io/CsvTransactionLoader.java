package com.carlcard.simulator.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.carlcard.simulator.model.Transaction;
import com.carlcard.simulator.model.TransactionCategory;
import com.carlcard.simulator.model.TransactionType;

/**
 * Utility class for loading Transaction data from a CSV file.
 * 
 * CsvTransactionLoader parses rows with date, amount, and category,
 * validates the format, and constructs Transaction instances for the model.
 */

public final class CsvTransactionLoader {

    public List<Transaction> load(String csvFilePath) throws IOException, CsvFormatException {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;

            // Skip header if present
            br.mark(1000);
            String first = br.readLine();
            if (first == null) return transactions;

            if (!looksLikeHeader(first)) {
                // No header → treat first line as data
                br.reset();
            }

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    throw new CsvFormatException("Malformed CSV line: " + line);
                }

                try {
                    LocalDate date = LocalDate.parse(parts[0].trim());
                    BigDecimal amount = new BigDecimal(parts[1].trim());
                    TransactionCategory category =
                            TransactionCategory.valueOf(parts[2].trim().toUpperCase());

                    Transaction t = new Transaction(
                            date,
                            amount.doubleValue(),
                            category.name(),
                            TransactionType.PURCHASE.name()
                    );

                    transactions.add(t);

                } catch (Exception e) {
                    throw new CsvFormatException("Invalid CSV data: " + line, e);
                }
            }
        }

        return transactions;
    }

    private boolean looksLikeHeader(String line) {
        String lower = line.toLowerCase();
        return lower.contains("date") && lower.contains("amount") && lower.contains("category");
    }
}