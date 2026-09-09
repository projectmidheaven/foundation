package org.midheaven.culture;

import org.junit.jupiter.api.Test;
import org.midheaven.lang.ParsingException;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class CultureTestCases {

    @Test
    public void parseCulture(){
        assertEquals(LanguageCode.PT.culture(),  Culture.parse("pt"));
        assertEquals(LanguageCode.PT.in(CountryCode.parse("BR")),  Culture.parse("pt-BR"));
        assertEquals(CountryCode.parse("BR").speaking(LanguageCode.PT),  Culture.parse("pt-BR"));
        assertEquals(CountryCode.parse("BR").speaking(LanguageCode.PT),  Culture.parse("pt_BR"));

        assertThrows(ParsingException.class, () ->  Culture.parse("somethingPretty"));
        assertThrows(ParsingException.class, () ->  Culture.parse("pt=BR"));
        assertThrows(ParsingException.class, () ->  Culture.parse("PT-br"));
    }

    @Test
    public void cultureLocale(){
        assertEquals(Locale.of("pt", "BR"),  Culture.parse("pt-BR").toLocale());
        assertEquals(Locale.of("pt", "BR").toString(),  Culture.parse("pt-BR").toString());
        assertEquals(Locale.of("pt"),  Culture.parse("pt").toLocale());
    }
    
    
    @Test
    public void cultureLanguageAndCountry(){
        var culture = Culture.parse("pt-BR");
        assertEquals( LanguageCode.parse("pt"), culture.languageCode());
        assertEquals( CountryCode.parse("BR"), culture.countryCode().orNull());

    }
    
    @Test
    public void parseCountryDivision(){
        assertEquals(new CountryDivisionCode("BR", "SP"),  CountryDivisionCode.parse("BR-SP"));
        assertEquals(new CountryDivisionCode("US", "NY"),  CountryDivisionCode.parse("US-NY"));
        assertEquals(new CountryDivisionCode("PT", "05"),  CountryDivisionCode.parse("PT-05"));
        
        assertEquals(CountryCode.parse("BR"),  CountryDivisionCode.parse("BR-SP").countryCode());
        assertEquals(CountryCode.parse("US"),  CountryDivisionCode.parse("US-NY").countryCode());
        assertEquals(CountryCode.parse("PT"),  CountryDivisionCode.parse("PT-05").countryCode());
        
        
        assertThrows(ParsingException.class, () ->  Culture.parse("somethingPretty"));
        assertThrows(ParsingException.class, () ->  Culture.parse("br=SP"));
        assertThrows(ParsingException.class, () ->  Culture.parse("pt-rj"));
        assertThrows(ParsingException.class, () ->  Culture.parse("BR_SP"));
    }
    
}
