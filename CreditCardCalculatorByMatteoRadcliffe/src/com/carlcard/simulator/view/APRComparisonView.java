package com.carlcard.simulator.view;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.Month;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

import com.carlcard.simulator.controller.APRComparisonController.MonthlyPoint;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class APRComparisonView extends JFrame {

    public APRComparisonView(Map<BigDecimal, List<MonthlyPoint>> data) {
        super("APR Impact Visualization");

        TimeSeriesCollection dataset = new TimeSeriesCollection();

        for (var entry : data.entrySet()) {
            BigDecimal apr = entry.getKey();
            List<MonthlyPoint> points = entry.getValue();

            TimeSeries series = new TimeSeries(apr + " APR");

            for (MonthlyPoint p : points) {
                LocalDate d = p.getDate();
                Month month = new Month(d.getMonthValue(), d.getYear());
                series.add(month, p.getValue().doubleValue());
            }

            dataset.addSeries(series);
        }

        JFreeChart chart = ChartFactory.createTimeSeriesChart(
                "Impact of APR on Ending Balance",
                "Month",
                "Ending Balance ($)",
                dataset,
                true,
                true,
                false
        );

        ChartPanel chartPanel = new ChartPanel(chart);

        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}