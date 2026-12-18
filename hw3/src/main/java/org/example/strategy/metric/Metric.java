package org.example.strategy.metric;

public interface Metric<T> {
    Double measure(T x, T y);
}
