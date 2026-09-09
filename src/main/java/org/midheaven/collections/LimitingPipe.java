package org.midheaven.collections;

import org.midheaven.math.Int;

final class LimitingPipe<T> extends Pipe<T,T, long[]> {

    private final long maxCount;

    /**
     * Creates a new LimitingPipe.
     * @param maxCount the maxCount value
     */
    public LimitingPipe(long maxCount) {
        this.maxCount = maxCount;
    }

    @Override
    Length estimateLength(Length previousPipeLength) {
        return previousPipeLength.min(Length.finite(Int.of(maxCount)));
    }


    @Override
    long[] newState(Enumerator<T> original, Length finalLength) {
        return new long[]{0};
    }

 
    @Override
    PipeMoveResult<T> move(Enumerator<T> original, long[] state) {
        if (state[0] < maxCount && original.moveNext()){
            state[0]++;
            return PipeMoveResult.moved(original.current());
        }
        return PipeMoveResult.notMoved();
    }

}
