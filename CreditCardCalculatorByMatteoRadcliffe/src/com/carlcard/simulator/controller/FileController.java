package com.carlcard.simulator.controller;

import java.io.IOException;

import com.carlcard.simulator.io.CsvFormatException;
import com.carlcard.simulator.io.CsvTransactionLoader;
import com.carlcard.simulator.model.AccountModel;

/**
 * Controller responsible for file-related actions.
 * 
 * FileController handles opening CSV files, invoking CsvTransactionLoader,
 * updating the AccountModel, and translating errors into user feedback.
 */

public final class FileController {

    private final AccountModel model;
    private final CsvTransactionLoader loader;

    public FileController(AccountModel model) {
        this.model = model;
        this.loader = new CsvTransactionLoader();
    }

    public void loadCsv(String path) throws IOException, CsvFormatException {
        // Loader parses the file
        loader.load(path);

        // AccountModel handles storage + FILE_LOADED event
        model.loadTransactions(path);
    }
}