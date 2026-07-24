package org.midheaven.math;

import org.midheaven.lang.NotNullable;

import java.math.BigDecimal;
import java.math.BigInteger;

public interface Numeric {
    
    int toInt();
    
    long toLong();
    
    float toFloat();
    
    double toDouble();
    
    @NotNullable
    BigInteger toBigInteger();
    
    @NotNullable
    BigDecimal toBigDecimal();
    
    @NotNullable
    Rational toRational();
    
}
