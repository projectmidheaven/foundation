package org.midheaven.math;

import java.time.LocalDate;

public record LocalDateChartPoint<T>(LocalDate date, T value) implements  ChartPoint<T> {
}
