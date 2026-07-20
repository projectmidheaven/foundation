package org.midheaven.math;

public record CategoryChartPoint<T>(String category, T value) implements  ChartPoint<T> {
}
