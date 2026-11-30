package net.avalara.avatax.rest.client.models;

import net.avalara.avatax.rest.client.enums.*;
import net.avalara.avatax.rest.client.serializer.JsonSerializer;

import java.lang.Override;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/*
 * AvaTax Software Development Kit for Java JRE based environments
 *
 * (c) 2004-2018 Avalara, Inc.
 *
 * For the full copyright and license information, please view the LICENSE
 * file that was distributed with this source code.
 *
 * @author     Dustin Welden <dustin.welden@avalara.com>
 * @copyright  2004-2018 Avalara, Inc.
 * @license    https://www.apache.org/licenses/LICENSE-2.0
 * @link       https://github.com/avadev/AvaTax-REST-V2-JRE-SDK
 * Swagger name: AvaTaxClient
 */

/**
 * Represents a vendor from whom you purchase products and/or services.
* This model inherits all properties from CustomerModel and adds vendor-specific functionality.
 */
public class VendorModel {


    private String customerCode;

    /**
     * Getter for customerCode
     *
     * The unique code identifying this vendor. Must be unique within your company.
    *  
    * This code should be used in the `customerCode` field of any call that creates or adjusts a transaction
    * in order to ensure that this vendor's tax determination (trusted, auto-accrue, or always-tax) is
    * correctly applied.
     */
    public String getCustomerCode() {
        return this.customerCode;
    }

    /**
     * Setter for customerCode
     *
     * The unique code identifying this vendor. Must be unique within your company.
    *  
    * This code should be used in the `customerCode` field of any call that creates or adjusts a transaction
    * in order to ensure that this vendor's tax determination (trusted, auto-accrue, or always-tax) is
    * correctly applied.
     */
    public void setCustomerCode(String value) {
        this.customerCode = value;
    }

    private Boolean isVendor;

    /**
     * Getter for isVendor
     *
     * Indicates whether this entity is a vendor.
    * This flag helps distinguish vendors from regular customers in the system.
    * Note: This field is automatically set to true for vendor endpoints and cannot be overridden by user filters.
     */
    public Boolean getIsVendor() {
        return this.isVendor;
    }

    /**
     * Setter for isVendor
     *
     * Indicates whether this entity is a vendor.
    * This flag helps distinguish vendors from regular customers in the system.
    * Note: This field is automatically set to true for vendor endpoints and cannot be overridden by user filters.
     */
    public void setIsVendor(Boolean value) {
        this.isVendor = value;
    }

    private VendorAdditionalInfoModel vendorAdditionalInfo;

    /**
     * Getter for vendorAdditionalInfo
     *
     * 
     */
    public VendorAdditionalInfoModel getVendorAdditionalInfo() {
        return this.vendorAdditionalInfo;
    }

    /**
     * Setter for vendorAdditionalInfo
     *
     * 
     */
    public void setVendorAdditionalInfo(VendorAdditionalInfoModel value) {
        this.vendorAdditionalInfo = value;
    }

    private Integer id;

    /**
     * Getter for id
     *
     * The unique ID number of this customer.
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * Setter for id
     *
     * The unique ID number of this customer.
     */
    public void setId(Integer value) {
        this.id = value;
    }

    private Integer companyId;

    /**
     * Getter for companyId
     *
     * The unique ID number of the AvaTax company that recorded this customer.
     */
    public Integer getCompanyId() {
        return this.companyId;
    }

    /**
     * Setter for companyId
     *
     * The unique ID number of the AvaTax company that recorded this customer.
     */
    public void setCompanyId(Integer value) {
        this.companyId = value;
    }

    private String alternateId;

    /**
     * Getter for alternateId
     *
     * A customer-configurable alternate ID number for this customer. You may set this value to match any
    * other system that would like to reference this customer record.
     */
    public String getAlternateId() {
        return this.alternateId;
    }

    /**
     * Setter for alternateId
     *
     * A customer-configurable alternate ID number for this customer. You may set this value to match any
    * other system that would like to reference this customer record.
     */
    public void setAlternateId(String value) {
        this.alternateId = value;
    }

    private String name;

    /**
     * Getter for name
     *
     * A friendly name identifying this customer.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * A friendly name identifying this customer.
     */
    public void setName(String value) {
        this.name = value;
    }

    private String attnName;

    /**
     * Getter for attnName
     *
     * Indicates the "Attn:" component of the address for this customer, if this customer requires mailings to be shipped
    * to the attention of a specific person or department name.
     */
    public String getAttnName() {
        return this.attnName;
    }

    /**
     * Setter for attnName
     *
     * Indicates the "Attn:" component of the address for this customer, if this customer requires mailings to be shipped
    * to the attention of a specific person or department name.
     */
    public void setAttnName(String value) {
        this.attnName = value;
    }

    private String line1;

    /**
     * Getter for line1
     *
     * First line of the street address of this customer.
     */
    public String getLine1() {
        return this.line1;
    }

    /**
     * Setter for line1
     *
     * First line of the street address of this customer.
     */
    public void setLine1(String value) {
        this.line1 = value;
    }

    private String line2;

    /**
     * Getter for line2
     *
     * Second line of the street address of this customer.
     */
    public String getLine2() {
        return this.line2;
    }

    /**
     * Setter for line2
     *
     * Second line of the street address of this customer.
     */
    public void setLine2(String value) {
        this.line2 = value;
    }

    private String city;

    /**
     * Getter for city
     *
     * City component of the street address of this customer.
     */
    public String getCity() {
        return this.city;
    }

    /**
     * Setter for city
     *
     * City component of the street address of this customer.
     */
    public void setCity(String value) {
        this.city = value;
    }

    private String postalCode;

    /**
     * Getter for postalCode
     *
     * Postal Code / Zip Code component of the address of this customer.
     */
    public String getPostalCode() {
        return this.postalCode;
    }

    /**
     * Setter for postalCode
     *
     * Postal Code / Zip Code component of the address of this customer.
     */
    public void setPostalCode(String value) {
        this.postalCode = value;
    }

    private String phoneNumber;

    /**
     * Getter for phoneNumber
     *
     * The main phone number for this customer.
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    /**
     * Setter for phoneNumber
     *
     * The main phone number for this customer.
     */
    public void setPhoneNumber(String value) {
        this.phoneNumber = value;
    }

    private String faxNumber;

    /**
     * Getter for faxNumber
     *
     * The fax phone number for this customer, if any.
     */
    public String getFaxNumber() {
        return this.faxNumber;
    }

    /**
     * Setter for faxNumber
     *
     * The fax phone number for this customer, if any.
     */
    public void setFaxNumber(String value) {
        this.faxNumber = value;
    }

    private String emailAddress;

    /**
     * Getter for emailAddress
     *
     * The main email address for this customer.
     */
    public String getEmailAddress() {
        return this.emailAddress;
    }

    /**
     * Setter for emailAddress
     *
     * The main email address for this customer.
     */
    public void setEmailAddress(String value) {
        this.emailAddress = value;
    }

    private String contactName;

    /**
     * Getter for contactName
     *
     * The name of the main contact person for this customer.
     */
    public String getContactName() {
        return this.contactName;
    }

    /**
     * Setter for contactName
     *
     * The name of the main contact person for this customer.
     */
    public void setContactName(String value) {
        this.contactName = value;
    }

    private Date lastTransaction;

    /**
     * Getter for lastTransaction
     *
     * Date when this customer last executed a transaction.
     */
    public Date getLastTransaction() {
        return this.lastTransaction;
    }

    /**
     * Setter for lastTransaction
     *
     * Date when this customer last executed a transaction.
     */
    public void setLastTransaction(Date value) {
        this.lastTransaction = value;
    }

    private Date createdDate;

    /**
     * Getter for createdDate
     *
     * The date when this record was created.
     */
    public Date getCreatedDate() {
        return this.createdDate;
    }

    /**
     * Setter for createdDate
     *
     * The date when this record was created.
     */
    public void setCreatedDate(Date value) {
        this.createdDate = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * The date/time when this record was last modified.
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * The date/time when this record was last modified.
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * Name or ISO 3166 code identifying the country.
    *  
    * This field supports many different country identifiers:
    *  * Two character ISO 3166 codes
    *  * Three character ISO 3166 codes
    *  * Fully spelled out names of the country in ISO supported languages
    *  * Common alternative spellings for many countries
    *  
    * For a full list of all supported codes and names, please see the Definitions API `ListCountries`.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * Name or ISO 3166 code identifying the country.
    *  
    * This field supports many different country identifiers:
    *  * Two character ISO 3166 codes
    *  * Three character ISO 3166 codes
    *  * Fully spelled out names of the country in ISO supported languages
    *  * Common alternative spellings for many countries
    *  
    * For a full list of all supported codes and names, please see the Definitions API `ListCountries`.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    private String region;

    /**
     * Getter for region
     *
     * ISO 3166 code identifying the region within the country.
    * Two and three character ISO 3166 region codes.
    * This is a required field if the country is US or CA. For other countries, this is an optional field.
    * For a full list of all supported codes, please see the Definitions API `ListRegions`.
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * Setter for region
     *
     * ISO 3166 code identifying the region within the country.
    * Two and three character ISO 3166 region codes.
    * This is a required field if the country is US or CA. For other countries, this is an optional field.
    * For a full list of all supported codes, please see the Definitions API `ListRegions`.
     */
    public void setRegion(String value) {
        this.region = value;
    }

    private String isoCode;

    /**
     * Getter for isoCode
     *
     * ISO 3166 code of the region, as recorded by CertCapture for the region in the `region` field.
    * This value is set automatically and cannot be specified when creating or updating a customer.
     */
    public String getIsoCode() {
        return this.isoCode;
    }

    /**
     * Setter for isoCode
     *
     * ISO 3166 code of the region, as recorded by CertCapture for the region in the `region` field.
    * This value is set automatically and cannot be specified when creating or updating a customer.
     */
    public void setIsoCode(String value) {
        this.isoCode = value;
    }

    private Boolean isBill;

    /**
     * Getter for isBill
     *
     * True if this customer record is specifically used for bill-to purposes.
     */
    public Boolean getIsBill() {
        return this.isBill;
    }

    /**
     * Setter for isBill
     *
     * True if this customer record is specifically used for bill-to purposes.
     */
    public void setIsBill(Boolean value) {
        this.isBill = value;
    }

    private Boolean isShip;

    /**
     * Getter for isShip
     *
     * True if this customer record is specifically used for ship-to purposes.
     */
    public Boolean getIsShip() {
        return this.isShip;
    }

    /**
     * Setter for isShip
     *
     * True if this customer record is specifically used for ship-to purposes.
     */
    public void setIsShip(Boolean value) {
        this.isShip = value;
    }

    private String taxpayerIdNumber;

    /**
     * Getter for taxpayerIdNumber
     *
     * For customers in the United States, this field is the federal taxpayer ID number. For businesses, this is
    * a Federal Employer Identification Number. For individuals, this will be a Social Security Number.
     */
    public String getTaxpayerIdNumber() {
        return this.taxpayerIdNumber;
    }

    /**
     * Setter for taxpayerIdNumber
     *
     * For customers in the United States, this field is the federal taxpayer ID number. For businesses, this is
    * a Federal Employer Identification Number. For individuals, this will be a Social Security Number.
     */
    public void setTaxpayerIdNumber(String value) {
        this.taxpayerIdNumber = value;
    }

    private ArrayList<CertificateModel> certificates;

    /**
     * Getter for certificates
     *
     * A list of exemption certficates that apply to this customer. You can fetch this data by specifying
    * `$include=certificates` when calling a customer fetch API.
     */
    public ArrayList<CertificateModel> getCertificates() {
        return this.certificates;
    }

    /**
     * Setter for certificates
     *
     * A list of exemption certficates that apply to this customer. You can fetch this data by specifying
    * `$include=certificates` when calling a customer fetch API.
     */
    public void setCertificates(ArrayList<CertificateModel> value) {
        this.certificates = value;
    }

    private ArrayList<CustomFieldModel> customFields;

    /**
     * Getter for customFields
     *
     * A list of custom fields defined on this customer.
    *  
    * For more information about custom fields, see the [Avalara Help Center article about custom fields](https://help.avalara.com/0021_Avalara_CertCapture/All_About_CertCapture/Edit_or_Remove_Details_about_Customers).
     */
    public ArrayList<CustomFieldModel> getCustomFields() {
        return this.customFields;
    }

    /**
     * Setter for customFields
     *
     * A list of custom fields defined on this customer.
    *  
    * For more information about custom fields, see the [Avalara Help Center article about custom fields](https://help.avalara.com/0021_Avalara_CertCapture/All_About_CertCapture/Edit_or_Remove_Details_about_Customers).
     */
    public void setCustomFields(ArrayList<CustomFieldModel> value) {
        this.customFields = value;
    }

    private ArrayList<ExposureZoneModel> exposureZones;

    /**
     * Getter for exposureZones
     *
     * A list of exposure zones where you do business with this customer.
    *  
    * To keep track of certificates that are needed for each customer, set this value to a list of all exposure zones where you
    * sell products to this customer. You can find a list of exposure zones by calling `ListExposureZones`.
    *  
    * This field is often called "Ship-To States" or "Ship-To Zones", since it generally refers to locations where you ship products
    * when this customer makes a purchase.
    *  
    * This field is useful for audit purposes since it helps you ensure you have the necessary certificates for each customer.
     */
    public ArrayList<ExposureZoneModel> getExposureZones() {
        return this.exposureZones;
    }

    /**
     * Setter for exposureZones
     *
     * A list of exposure zones where you do business with this customer.
    *  
    * To keep track of certificates that are needed for each customer, set this value to a list of all exposure zones where you
    * sell products to this customer. You can find a list of exposure zones by calling `ListExposureZones`.
    *  
    * This field is often called "Ship-To States" or "Ship-To Zones", since it generally refers to locations where you ship products
    * when this customer makes a purchase.
    *  
    * This field is useful for audit purposes since it helps you ensure you have the necessary certificates for each customer.
     */
    public void setExposureZones(ArrayList<ExposureZoneModel> value) {
        this.exposureZones = value;
    }

    private ArrayList<CustomerModel> billTos;

    /**
     * Getter for billTos
     *
     * A list of bill-to customer records that are connected to this ship-to customer.
    *  
    * Customer records represent businesses or individuals who can provide exemption certificates. Some customers
    * may have certificates that are linked to their shipping address or their billing address. To group these
    * customer records together, you may link multiple bill-to and ship-to addresses together to represent a single
    * entity that has multiple different addresses of different kinds.
     */
    public ArrayList<CustomerModel> getBillTos() {
        return this.billTos;
    }

    /**
     * Setter for billTos
     *
     * A list of bill-to customer records that are connected to this ship-to customer.
    *  
    * Customer records represent businesses or individuals who can provide exemption certificates. Some customers
    * may have certificates that are linked to their shipping address or their billing address. To group these
    * customer records together, you may link multiple bill-to and ship-to addresses together to represent a single
    * entity that has multiple different addresses of different kinds.
     */
    public void setBillTos(ArrayList<CustomerModel> value) {
        this.billTos = value;
    }

    private ArrayList<CustomerModel> shipTos;

    /**
     * Getter for shipTos
     *
     * A list of ship-to customer records that are connected to this bill-to customer.
    *  
    * Customer records represent businesses or individuals who can provide exemption certificates. Some customers
    * may have certificates that are linked to their shipping address or their billing address. To group these
    * customer records together, you may link multiple bill-to and ship-to addresses together to represent a single
    * entity that has multiple different addresses of different kinds.
     */
    public ArrayList<CustomerModel> getShipTos() {
        return this.shipTos;
    }

    /**
     * Setter for shipTos
     *
     * A list of ship-to customer records that are connected to this bill-to customer.
    *  
    * Customer records represent businesses or individuals who can provide exemption certificates. Some customers
    * may have certificates that are linked to their shipping address or their billing address. To group these
    * customer records together, you may link multiple bill-to and ship-to addresses together to represent a single
    * entity that has multiple different addresses of different kinds.
     */
    public void setShipTos(ArrayList<CustomerModel> value) {
        this.shipTos = value;
    }

    private ArrayList<CustomerAttributeModel> attributes;

    /**
     * Getter for attributes
     *
     * A list of attributes that apply to this customer.
    *  
    * You can fetch this data by specifying `$include=attributes` when calling a customer fetch API.
     */
    public ArrayList<CustomerAttributeModel> getAttributes() {
        return this.attributes;
    }

    /**
     * Setter for attributes
     *
     * A list of attributes that apply to this customer.
    *  
    * You can fetch this data by specifying `$include=attributes` when calling a customer fetch API.
     */
    public void setAttributes(ArrayList<CustomerAttributeModel> value) {
        this.attributes = value;
    }

    private ArrayList<ActiveCertificateModel> activeCertificates;

    /**
     * Getter for activeCertificates
     *
     * A list of active certificates with exemption reasons.
     */
    public ArrayList<ActiveCertificateModel> getActiveCertificates() {
        return this.activeCertificates;
    }

    /**
     * Setter for activeCertificates
     *
     * A list of active certificates with exemption reasons.
     */
    public void setActiveCertificates(ArrayList<ActiveCertificateModel> value) {
        this.activeCertificates = value;
    }

    private ArrayList<HistoryModel> histories;

    /**
     * Getter for histories
     *
     * A list of field update histories for this customer.
     */
    public ArrayList<HistoryModel> getHistories() {
        return this.histories;
    }

    /**
     * Setter for histories
     *
     * A list of field update histories for this customer.
     */
    public void setHistories(ArrayList<HistoryModel> value) {
        this.histories = value;
    }

    private ArrayList<CertificateLogModel> logs;

    /**
     * Getter for logs
     *
     * A list of logs for this customer.
     */
    public ArrayList<CertificateLogModel> getLogs() {
        return this.logs;
    }

    /**
     * Setter for logs
     *
     * A list of logs for this customer.
     */
    public void setLogs(ArrayList<CertificateLogModel> value) {
        this.logs = value;
    }

    private ArrayList<StateModel> shipToStates;

    /**
     * Getter for shipToStates
     *
     * A list of states where this customer ships to.
     */
    public ArrayList<StateModel> getShipToStates() {
        return this.shipToStates;
    }

    /**
     * Setter for shipToStates
     *
     * A list of states where this customer ships to.
     */
    public void setShipToStates(ArrayList<StateModel> value) {
        this.shipToStates = value;
    }

    /**
     * Returns a JSON string representation of VendorModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
