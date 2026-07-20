package org.midheaven.math;

public sealed interface ChartPoint<T>
    permits LocalDateChartPoint, XYChartPoint, CategoryChartPoint
{
    
     T value();
}
