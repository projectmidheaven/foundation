package org.midheaven.collections;

abstract class AbstractBaseSequence<T> implements Sequence<T>{
    
    @Override
    public final boolean equals(Object other){
        return other instanceof Sequence that
                   && AssortmentSupport.equals(this, that);
    }
    
    @Override
    public int hashCode (){
        return count().hashCode();
    }
    
    @Override
    public String toString (){
        return AssortmentSupport.toString(this, '[', ']');
    }
    
}
