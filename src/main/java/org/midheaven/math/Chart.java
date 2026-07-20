package org.midheaven.math;

import org.midheaven.collections.ResizableSequence;
import org.midheaven.collections.Sequence;

public class Chart {
    
    private final ResizableSequence<ChartSeries<?>> series = Sequence.builder().resizable().empty();
    
    public Chart addSeries(ChartSeries<?> series){
        this.series.add(series);
        return this;
    }
    
    public Sequence<ChartSeries<?>> series(){
        return series;
    }
}

