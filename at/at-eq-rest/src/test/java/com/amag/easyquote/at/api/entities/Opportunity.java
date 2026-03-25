package com.amag.easyquote.at.api.entities;

import com.amag.easyquote.at.utils.LocalizationHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Opportunity extends  BasicEntity{
    public Customer customer;
    public String opportunityValue;
    public String type;
    public String closingDate;
    public String created;
    public String accountManager;
    public String opportunityName;
    public String stage;
    public String natureOfService;
    public String renewalMonth;
    public String renewalYear;
    public String customerStatus;
    public String endUser;
    public String hwStatus;
    public String region;
    public String startDate;
    public String startDateAssumed;
    public String endDate;
    public String endDateAssumed;
    public String opportunityCurrency;
    public String purchasePrice;
    public String purchasePriceCurrency;
    public String listPrice;
    public String listPriceCurrency;
    public String ranking;
    public String margin;
    public String campaign;
    public String sla;
    public String saleUnit;
    public String notes;
    public String competition;
    public String dropIn;
    public String delayedExpectedOrder;
    public String leadSource;
    public String estimatedUpsellAmount;
    public String estimatedUpsellAmountCurrency;
    public String remarks;
    public String hasHigherSLA;
    public String isMultiYear;
    public String hasAdditionalHardware;
    public String hasServiceCredits;
    public List<Supplier> suppliers;
    public String suppliersString;
    public String rfq;
    public Opportunity withRFQ(String rfqString){
        rfq=rfqString;
        return this;
    }
    public Opportunity(HashMap attributes) {
        this.entityType=BasicEntityTypeEnum.OPPORTUNITY;
        initEntityFromMap(attributes,true);
    }

    public Opportunity() {
        this.entityType=BasicEntityTypeEnum.OPPORTUNITY;
    }

    @Override
    public Opportunity initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.customer = new Customer((String)setParameter(getEntityAttributeFromMap(attributes,"customer", LocalizationHelper.getLocValue("OPP.TH_CUSTOMER")),null,this.customer, doReplace));
            this.type = (String)setParameter(getEntityAttributeFromMap(attributes,"type",LocalizationHelper.getLocValue("OPP.TH_TYPE")),null,this.type, doReplace);
            this.created = (String)setParameter(getEntityAttributeFromMap(attributes,"created",LocalizationHelper.getLocValue("OPP.TH_CREATED")),null,this.created, doReplace);
            this.accountManager = (String)setParameter(getEntityAttributeFromMap(attributes,"accountManager",LocalizationHelper.getLocValue("OPP.TH_ACCOUNT_MANAGER")),null,this.accountManager, doReplace);
            //General Info
            this.natureOfService =(String)setParameter(getEntityAttributeFromMap(attributes,"nature_of_service","Nature Of Service"),null,this.natureOfService, doReplace);
            this.renewalMonth =(String)setParameter(getEntityAttributeFromMap(attributes,"renewal_month","Ren Month"),null,this.renewalMonth, doReplace);
            this.renewalYear =(String)setParameter(getEntityAttributeFromMap(attributes,"renewal_year","Ren Year"),null,this.renewalYear, doReplace);
            this.customerStatus =(String)setParameter(getEntityAttributeFromMap(attributes,"customer_status","Customer Status"),null,this.customerStatus, doReplace);
            this.opportunityName =(String)setParameter(getEntityAttributeFromMap(attributes,"project_name","opportunity_name","opportunityName",LocalizationHelper.getLocValue("WW.TABLE.OPPORTUNITY_NAME")),null,this.opportunityName, doReplace);
            this.endUser =(String)setParameter(getEntityAttributeFromMap(attributes,"end_user_name","End User"),null,this.endUser, doReplace);
            this.hwStatus =(String)setParameter(getEntityAttributeFromMap(attributes,"hardware_status","HW Status"),null,this.hwStatus, doReplace);
            this.region =(String)setParameter(getEntityAttributeFromMap(attributes,"region_name","Region"),null,this.region, doReplace);
            this.startDate =(String)setParameter(getEntityAttributeFromMap(attributes,"opportunity_start_date","Start Date"),null,this.startDate, doReplace);
            this.startDateAssumed =(String)setParameter(getEntityAttributeFromMap(attributes,"is_opportunity_start_date_assumed","Start Date Assumed"),null,this.startDate, doReplace);
            this.endDate =(String)setParameter(getEntityAttributeFromMap(attributes,"opportunity_end_date","End Date"),null,this.endDate, doReplace);
            this.endDateAssumed =(String)setParameter(getEntityAttributeFromMap(attributes,"is_opportunity_end_date_assumed","End Date Assumed"),null,this.endDateAssumed, doReplace);
            this.opportunityValue =(String)setParameter(getEntityAttributeFromMap(attributes,"opportunity_amount","opportunityValue","Opportunity Value"),null,this.opportunityValue, doReplace);
            this.opportunityCurrency =(String)setParameter(getEntityAttributeFromMap(attributes,"opportunity_amount_currency_code","Opportunity Price Currency"),null,this.opportunityCurrency, doReplace);
            this.purchasePrice =(String)setParameter(getEntityAttributeFromMap(attributes,"purchase_price","Purchase Price"),null,this.purchasePrice, doReplace);
            this.purchasePriceCurrency =(String)setParameter(getEntityAttributeFromMap(attributes,"purchase_price_currency_code","Purchase Price Currency"),null,this.purchasePriceCurrency, doReplace);
            this.listPrice =(String)setParameter(getEntityAttributeFromMap(attributes,"list_price","List Price"),null,this.listPrice, doReplace);
            this.listPriceCurrency =(String)setParameter(getEntityAttributeFromMap(attributes,"purchase_price_currency_code","List Price Currency"),null,this.listPriceCurrency, doReplace);
            this.margin =(String)setParameter(getEntityAttributeFromMap(attributes,"margin_value","Margin"),null,this.margin, doReplace);
            this.closingDate =(String)setParameter(getEntityAttributeFromMap(attributes,"opportunity_closing_date","closingDate","Closing Date"),null,this.closingDate, doReplace);
            this.campaign =(String)setParameter(getEntityAttributeFromMap(attributes,"campaign_name","Campaign"),null,this.campaign, doReplace);
            this.sla =(String)setParameter(getEntityAttributeFromMap(attributes,"service_level_agreement_id","SLA"),null,this.sla, doReplace);
            this.saleUnit =(String)setParameter(getEntityAttributeFromMap(attributes,"sale_unit_name",LocalizationHelper.getLocValue("OPP.TH_SALES_UNIT")),null,this.saleUnit, doReplace);
            this.notes =(String)setParameter(getEntityAttributeFromMap(attributes,"notes","Notes"),null,this.notes, doReplace);
            this.competition =(String)setParameter(getEntityAttributeFromMap(attributes,"competition_name","Competition"),null,this.competition, doReplace);
            this.delayedExpectedOrder =(String)setParameter(getEntityAttributeFromMap(attributes,"expected_order_date","Delayed - Expected order"),null,this.delayedExpectedOrder, doReplace);
            this.dropIn =(String)setParameter(getEntityAttributeFromMap(attributes,"drop_in","Drop In"),null,this.dropIn, doReplace);
            this.leadSource =(String)setParameter(getEntityAttributeFromMap(attributes,"lead_source_name","Lead Source"),null,this.leadSource, doReplace);
            this.estimatedUpsellAmount =(String)setParameter(getEntityAttributeFromMap(attributes,"estimated_upsell_amount","Estimated upsell amount"),null,this.estimatedUpsellAmount, doReplace);
            this.estimatedUpsellAmountCurrency =(String)setParameter(getEntityAttributeFromMap(attributes,"estimated_upsell_amount_currency_code","Estimated upsell amount currency"),null,this.estimatedUpsellAmount, doReplace);
            this.remarks =(String)setParameter(getEntityAttributeFromMap(attributes,"remarks","Remarks"),null,this.remarks, doReplace);
            this.hasHigherSLA =(String) setParameter(getEntityAttributeFromMap(attributes,"has_higher_sla","Has higher SLA"),null,this.hasHigherSLA, doReplace);
            this.hasAdditionalHardware =(String) setParameter(getEntityAttributeFromMap(attributes,"has_additional_hardware","Has additional hardware"),null,this.hasAdditionalHardware, doReplace);
            this.isMultiYear =(String) setParameter(getEntityAttributeFromMap(attributes,"is_multi_year","Is multi year"),null,this.isMultiYear, doReplace);
            this.hasServiceCredits =(String) setParameter(getEntityAttributeFromMap(attributes,"has_service_credits","Has service credits"),null,this.hasServiceCredits, doReplace);

            if (attributes.get("suppliers") instanceof ArrayList){
                this.suppliers=(ArrayList)attributes.get("suppliers");
            }else {
                this.suppliersString = (String)setParameter(attributes.get("suppliers"), null, this.suppliersString, doReplace);
            }
        }
        return this;
    }
}