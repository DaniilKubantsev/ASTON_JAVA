package org.example.strategy.space;

import org.example.strategy.metric.Metric;

public class RealMetricSpace implements MetricSpace<Double> {
    private final Metric<Double> metric;

    public RealMetricSpace(Metric<Double> metric) {
        this.metric = metric;
    }

    @Override
    public double getDistance(Double x, Double y) {
        return metric.measure(x, y);
    }
}
