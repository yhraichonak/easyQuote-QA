package com.amag.easyquote.at.api.entities;

import java.util.HashMap;

public class Margin extends BasicEntity {

  private String m_value;
  private String m_quoteType;
  private String m_country;
  private String m_vendor;
  
  public Margin( HashMap p_attributes ) {
    entityType=BasicEntityTypeEnum.MARGIN;
    initEntityFromMap( p_attributes, true );
  }
  
  @Override
  public Margin initEntityFromMap( HashMap p_attributes, Boolean p_doReplace ) {
    if( p_attributes != null ) {
      super.initEntityFromMap( p_attributes, p_doReplace );
      m_value = (String) setParameter( p_attributes.get( "value" ), null, m_value, p_doReplace );
      m_quoteType = (String) setParameter( p_attributes.get( "quote_type" ), null, m_quoteType, p_doReplace );
      m_country = (String) setParameter( p_attributes.get( "country" ), null, m_country, p_doReplace );
      m_vendor = (String) setParameter( p_attributes.get( "vendor" ), null, m_vendor, p_doReplace );
    }
    return this;
  }

  public String getValue() {
    return m_value;
  }
  public String getQuoteType() {
    return m_quoteType;
  }
  public String getCountry() {
    return m_country;
  }
  public String getVendor() {
    return m_vendor;
  }
  
}
