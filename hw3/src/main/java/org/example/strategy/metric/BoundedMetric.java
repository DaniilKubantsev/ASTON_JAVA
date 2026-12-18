package org.example.strategy.metric;

public class BoundedMetric implements Metric<Double>{

    @Override
    public Double measure(Double x, Double y) {
        if (x.equals(y)) return 0.0;

        double diff = Math.abs(x - y);
        double denominator = 1 + diff;
        return diff / denominator;
    }
}
