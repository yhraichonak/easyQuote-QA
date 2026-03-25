package com.amag.easyquote.at.api.entities;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;

public class Country extends BasicEntity {

  public String m_name;
  public String m_isoCode;
  public String m_defaultCurrency;
  public String m_currencyCode;
  public String m_currencyName;
  public String m_currencySymbol;

  public Country() {
  }

  public Country(HashMap attributes) {
    this.entityType = BasicEntityTypeEnum.COUNTRY;
    initEntityFromMap(attributes,true);
  }

  @Override
  public Country initEntityFromMap(HashMap attributes, Boolean doReplace) {
    if (attributes != null) {
      super.initEntityFromMap( attributes, doReplace );
      m_name = (String) setParameter( attributes.get( "name" ), null, m_name, doReplace );
      m_isoCode = (String) setParameter( attributes.get( "iso_3166_2" ), null, m_isoCode, doReplace );
      m_defaultCurrency = (String) setParameter( attributes.get( "default_currency" ), null, m_defaultCurrency, doReplace );
      m_currencyCode = (String) setParameter( attributes.get( "currency_code" ), null, m_currencyCode, doReplace );
      m_currencyName = (String) setParameter( attributes.get( "currency_name" ), null, m_currencyName, doReplace );
      m_currencySymbol = (String) setParameter( attributes.get( "currency_symbol" ), null, m_currencySymbol, doReplace );
    }
    return this;
  }
    
  @Override
  public String asJSONString() {
    String resultString;
    HashMap<String, Object> result = new HashMap<>();
    try {
        if ((id != null) && (!id.equalsIgnoreCase(""))) {
            result.put("id", id);
        }
        result.put("name", m_name);
        result.put("iso_3166_2", m_isoCode);
        result.put("default_currency", m_defaultCurrency);
        result.put("currency_code", m_currencyCode);
        result.put("currency_name", m_currencyName);
        result.put("currency_symbol", m_currencySymbol);
        resultString = new ObjectMapper().writeValueAsString(result);
    } catch (Throwable t) {
        throw new AssertionError("There is an error during the attempt to parse JSON", t);
    }
    return resultString;
  }
  
}