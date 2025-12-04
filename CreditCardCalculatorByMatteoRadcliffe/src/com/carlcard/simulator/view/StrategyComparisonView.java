package com.carlcard.simulator.view;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

import com.carlcard.simulator.controller.StrategyComparisonController.MonthlyPoint;
import com.carlcard.simulator.strategies.payment.PaymentBehaviorType;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.Month;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;
import org.jfree.data.xy.XYDataset;

public final class StrategyComparisonView extends JFrame {

    public StrategyComparisonView(Map<PaymentBehaviorType, List<MonthlyPoint>> data) {
        super("Payment Strategy Comparison");

        XYDataset dataset = buildDataset(data);

        JFreeChart chart = ChartFactory.createTimeSeriesChart(
                "Ending Balance Over Time",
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
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
    }

    private XYDataset buildDataset(Map<PaymentBehaviorType, List<MonthlyPoint>> data) {
        TimeSeriesCollection collection = new TimeSeriesCollection();

        for (var entry : data.entrySet()) {
            PaymentBehaviorType behavior = entry.getKey();
            List<MonthlyPoint> points = entry.getValue();

            TimeSeries series = new TimeSeries(behavior.name());

            for (MonthlyPoint p : points) {
                LocalDate d = p.getDate();
                Month m = new Month(d.getMonthValue(), d.getYear());
                series.add(m, p.getValue().doubleValue());
            }

            collection.addSeries(series);
        }

        return collection;
    }
}