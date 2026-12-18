package org.example.strategy.space;

public interface Metric<T> {
    Double measure(T first, T second);
}
