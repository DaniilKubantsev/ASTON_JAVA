package org.example.strategy.space;

import org.example.strategy.metric.Metric;

public interface MetricSpace<T> {
    double getDistance(T x, T y);
}
