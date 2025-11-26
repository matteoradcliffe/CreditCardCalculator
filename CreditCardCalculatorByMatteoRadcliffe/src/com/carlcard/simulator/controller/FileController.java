package com.carlcard.simulator.controller;

import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import com.carlcard.simulator.io.CsvFormatException;
import com.carlcard.simulator.io.CsvTransactionLoader;
import com.carlcard.simulator.model.AccountModel;

public final class FileController {

    private final AccountModel model;
    private final CsvTransactionLoader loader;

    public FileController(AccountModel model) {
        this.model = model;
        this.loader = new CsvTransactionLoader();
    }

    public void loadCsv() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select CSV File");

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            return; // user cancelled
        }

        File file = chooser.getSelectedFile();
        String path = file.getAbsolutePath();

        try {
            // First parse the CSV to validate
            loader.load(path);

            // Then load transactions into the model
            model.setCsvPath(path);
            model.loadTransactions(path);

        } catch (CsvFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "CSV format error: " + e.getMessage(),
                    "CSV Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Could not read file: " + e.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}