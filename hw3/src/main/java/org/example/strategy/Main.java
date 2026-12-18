package org.example.strategy;

import org.example.strategy.metric.BoundedMetric;
import org.example.strategy.metric.EuclideanMetric;
import org.example.strategy.metric.LogarithmicMetric;
import org.example.strategy.space.RealMetricSpace;

public class Main {

    public static void main(String[] args) {
        final var boundedMetric = new BoundedMetric();
        final var euclideanMetric = new EuclideanMetric();
        final var logarithmicMetric = new LogarithmicMetric();

        final var boundedSpace = new RealMetricSpace(boundedMetric);
        final var euclideanSpace = new RealMetricSpace(euclideanMetric);
        final var logarithmicSpace = new RealMetricSpace(logarithmicMetric);

        System.out.println(boundedSpace.getDistance(1.25, 3.56));
        System.out.println(euclideanSpace.getDistance(1.25, 3.56));
        System.out.println(logarithmicSpace.getDistance(1.25, 3.56));
    }

}
