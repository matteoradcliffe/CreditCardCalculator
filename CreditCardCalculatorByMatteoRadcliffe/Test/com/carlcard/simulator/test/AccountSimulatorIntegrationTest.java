package com.carlcard.simulator.test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.carlcard.simulator.io.CsvTransactionLoader;
import com.carlcard.simulator.model.AccountSimulationConfig;
import com.carlcard.simulator.model.AccountSimulationResult;
import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.model.MonthlyStatement;
import com.carlcard.simulator.model.Transaction;
import com.carlcard.simulator.strategies.interest.InterestMethodType;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;
import com.carlcard.simulator.model.AccountSimulator;

public class AccountSimulatorIntegrationTest {

    @Test
    public void testAccountSimulationIntegration() throws Exception {

        // Load small CSV from test/data folder
        String csvPath = Paths.get("test", "data", "sample.csv").toString();
        CsvTransactionLoader loader = new CsvTransactionLoader();
        List<Transaction> transactions = loader.load(csvPath);

        CreditCardAccount account = new CreditCardAccount(
                new BigDecimal("0.35"), // APR
                new BigDecimal("0.40")  // penalty APR placeholder
        );

        // Add transactions to the account
        for (Transaction t : transactions) {
            account.addTransaction(t);
        }

        // Build simulation config
        AccountSimulationConfig config = new AccountSimulationConfig(
                PaymentBehaviorType.EARLY_TRANSACTOR,
                InterestMethodType.AVERAGE_DAILY_BALANCE,
                BigDecimal.ZERO,           // starting balance
                new BigDecimal("0.35"),    // APR
                new BigDecimal("0.40"),    // penalty APR
                csvPath
        );

        // Run simulation
        AccountSimulator simulator = new AccountSimulator(account, config);
        AccountSimulationResult result = simulator.runSimulation();

        // Assertions
        assertNotNull(result, "Simulation result should not be null.");
        assertTrue(result.getStatements().size() > 0, "Should generate at least one monthly statement.");
        
        MonthlyStatement lastStatement = result.getStatements()
                                               .get(result.getStatements().size() - 1);

        assertTrue(lastStatement.getEndingBalance().compareTo(BigDecimal.ZERO) >= 0,
                "Final balance should be >= 0");

        assertTrue(result.getTotalInterest().compareTo(BigDecimal.ZERO) >= 0,
                "Total interest should be computed and non-negative.");
    }
}