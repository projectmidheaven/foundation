package org.midheaven.culture;

import org.midheaven.lang.Check;
import org.midheaven.lang.Parser;
import org.midheaven.lang.Strings;

public class CountryDivisionCode {
    
    
    private static final Parser<CountryDivisionCode> PARSER =  new Parser<CountryDivisionCode>() {
        @Override
        public String removeIllegalChars(String text) {
            // something like US-NY ,  BR-SP or PT-05
            return Strings.Transform.create()
                       .thenRemoveAllSymbolsExcept('-')
                       .apply(text);
        }
        
        @Override
        public CountryDivisionCode wrap(String text) {
            var parts = text.split("-");
            return new CountryDivisionCode(parts[0], parts[1]);
        }
    };
    
    public static CountryDivisionCode parse(String code){
        return PARSER.parse(code);
    }
    
    public static CountryDivisionCode of(CountryCode code, String divisionCode){
        Check.argumentIsNotNull(code, "code");
        Check.argumentIsNotBlank(divisionCode, "divisionCode");
        return new CountryDivisionCode(code.isoCode(), divisionCode);
    }
    
    private final String countryIsoCode;
    private final String divisionIsoCode;
    
    CountryDivisionCode(String countryIsoCode, String divisionIsoCode){
        this.countryIsoCode = countryIsoCode;
        this.divisionIsoCode = divisionIsoCode;
    }
    
    public CountryCode countryCode(){
        return new CountryCode(this.countryIsoCode);
    }
    
    public String isoCode(){
        return countryIsoCode + "-" + divisionIsoCode;
    }
    
    public String subDivisionIsoCode(){
        return divisionIsoCode;
    }
    
    public String toString(){
        return isoCode();
    }
    
    @Override
    public boolean equals(Object other){
        return other instanceof CountryDivisionCode that
                   && this.divisionIsoCode.equals(that.divisionIsoCode)
                   && this.countryIsoCode.equals(that.countryIsoCode)
            ;
    }
    
    @Override
    public int hashCode( ){
        return this.divisionIsoCode.hashCode();
    }
    
}
