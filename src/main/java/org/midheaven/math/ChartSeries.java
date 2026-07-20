package org.midheaven.math;

import org.midheaven.collections.ResizableSequence;
import org.midheaven.collections.Sequence;

public class ChartSeries<T> {

    private final ResizableSequence<ChartPoint<T>> points = Sequence.builder().resizable().empty();
    
    public ChartSeries<T> addPoint(ChartPoint<T> point){
        points.add(point);
        return this;
    }
    
    public Sequence<ChartPoint<T>> points(){
        return points;
    }
}

