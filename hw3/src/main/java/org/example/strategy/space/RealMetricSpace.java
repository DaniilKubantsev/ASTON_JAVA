package org.example.strategy.space;

import org.example.strategy.metric.Metric;

public class MetricSpace<T> {
    private final Metric<T> metric;

    protected MetricSpace(Metric<T> metric) {
        this.metric = metric;
    }

    public double getDistance(T x, T y) {
        return metric.measure(x, y);
    }
}
