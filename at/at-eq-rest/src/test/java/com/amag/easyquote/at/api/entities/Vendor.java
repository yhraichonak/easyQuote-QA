package com.amag.easyquote.at.api.entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Vendor extends  BasicEntity {
  
    public String m_name;
    public String m_shortCode;
    public List<String> m_countries;
    
    
    public Vendor() {
      entityType = BasicEntityTypeEnum.VENDOR;
    }
    
    public Vendor( HashMap p_vendorDetails ) {
      entityType = BasicEntityTypeEnum.VENDOR;
      initEntityFromMap( p_vendorDetails, true );
    }
    
    @Override
    public Vendor initEntityFromMap( HashMap p_attributes, Boolean p_doReplace ) {
      if( p_attributes != null ) {
        m_name = (String) setParameter( p_attributes.get( "name" ), null, m_name, p_doReplace );
        m_shortCode = (String) setParameter( p_attributes.get( "short_code" ), null, m_shortCode, p_doReplace );
        m_countries = parseCountries( p_attributes, p_doReplace );
      }
      return this;
    }

    private ArrayList<String> parseCountries( HashMap p_attributes, Boolean p_doReplace ) {
      return p_attributes.get( "countries" ) == null
          ? null
          : new ArrayList<>( (ArrayList<String>) setParameter( p_attributes.get( "countries" ), null, m_countries, p_doReplace ) );
    }
}