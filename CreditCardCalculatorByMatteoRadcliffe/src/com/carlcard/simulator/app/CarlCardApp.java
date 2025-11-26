package com.carlcard.simulator.app;

import java.math.BigDecimal;

import javax.swing.SwingUtilities;

import com.carlcard.simulator.controller.MainController;
import com.carlcard.simulator.model.AccountModel;
import com.carlcard.simulator.model.AccountSimulationConfig;
import com.carlcard.simulator.model.CreditCardAccount;
import com.carlcard.simulator.strategies.interest.InterestMethodType;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;
import com.carlcard.simulator.view.MainFrame;

/**
 * Entry point for the CarlCard Simulator application.
 */
public class CarlCardApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Default starting configuration
            AccountSimulationConfig config = new AccountSimulationConfig(
                    PaymentBehaviorType.EARLY_TRANSACTOR,
                    InterestMethodType.AVERAGE_DAILY_BALANCE,
                    BigDecimal.ZERO,            // starting balance
                    new BigDecimal("0.35"),     // apr (35%)
                    new BigDecimal("0.45"),     // penalty apr (45%)
                    ""                          // csv path placeholder
            );

            // Create model + credit card account
            CreditCardAccount account = new CreditCardAccount(
                    new BigDecimal("0.35"),
                    new BigDecimal("0.45")
            );

            AccountModel model = new AccountModel(account);
            MainController controller = new MainController(model);
            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
        });
    }
}