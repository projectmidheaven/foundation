package org.midheaven.math;


public record XYChartPoint<X,Y>(X x, Y value) implements  ChartPoint<Y> {
}
