package org.example.strategy.metric;

public class HordalMetric implements Metric<Double>{

    @Override
    public Double measure(Double x, Double y) {
        if (x.equals(y)) return 0.0;

        double diff = Math.abs(x - y);
        double denom = Math.sqrt((1.0 + x * x) * (1.0 + y * y));
        return (2.0 * diff) / denom;
    }
}
