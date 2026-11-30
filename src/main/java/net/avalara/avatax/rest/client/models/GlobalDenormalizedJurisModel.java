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
 * Represents a single legal taxing jurisdiction within a specific tax region, sourced from the
* AvaTaxGlobal database.
 */
public class GlobalDenormalizedJurisModel {


    private Integer jurisdictionId;

    /**
     * Getter for jurisdictionId
     *
     * The jurisdiction's id.
     */
    public Integer getJurisdictionId() {
        return this.jurisdictionId;
    }

    /**
     * Setter for jurisdictionId
     *
     * The jurisdiction's id.
     */
    public void setJurisdictionId(Integer value) {
        this.jurisdictionId = value;
    }

    private String jurisdictionCode;

    /**
     * Getter for jurisdictionCode
     *
     * The jurisdiction's code.
     */
    public String getJurisdictionCode() {
        return this.jurisdictionCode;
    }

    /**
     * Setter for jurisdictionCode
     *
     * The jurisdiction's code.
     */
    public void setJurisdictionCode(String value) {
        this.jurisdictionCode = value;
    }

    private String jurisdictionTypeId;

    /**
     * Getter for jurisdictionTypeId
     *
     * The jurisdiction's type, for example `CNT`, `STA`, `CTY` or `CIT`.
     */
    public String getJurisdictionTypeId() {
        return this.jurisdictionTypeId;
    }

    /**
     * Setter for jurisdictionTypeId
     *
     * The jurisdiction's type, for example `CNT`, `STA`, `CTY` or `CIT`.
     */
    public void setJurisdictionTypeId(String value) {
        this.jurisdictionTypeId = value;
    }

    private String longName;

    /**
     * Getter for longName
     *
     * The jurisdiction's full name.
     */
    public String getLongName() {
        return this.longName;
    }

    /**
     * Setter for longName
     *
     * The jurisdiction's full name.
     */
    public void setLongName(String value) {
        this.longName = value;
    }

    private String shortName;

    /**
     * Getter for shortName
     *
     * The jurisdiction's abbreviated name.
     */
    public String getShortName() {
        return this.shortName;
    }

    /**
     * Setter for shortName
     *
     * The jurisdiction's abbreviated name.
     */
    public void setShortName(String value) {
        this.shortName = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * Name or ISO 3166 code identifying the country of this jurisdiction.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * Name or ISO 3166 code identifying the country of this jurisdiction.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    private String state;

    /**
     * Getter for state
     *
     * Name or ISO 3166 code identifying the region within the country.
     */
    public String getState() {
        return this.state;
    }

    /**
     * Setter for state
     *
     * Name or ISO 3166 code identifying the region within the country.
     */
    public void setState(String value) {
        this.state = value;
    }

    private String county;

    /**
     * Getter for county
     *
     * The name of the county.
     */
    public String getCounty() {
        return this.county;
    }

    /**
     * Setter for county
     *
     * The name of the county.
     */
    public void setCounty(String value) {
        this.county = value;
    }

    private String city;

    /**
     * Getter for city
     *
     * The name of the city.
     */
    public String getCity() {
        return this.city;
    }

    /**
     * Setter for city
     *
     * The name of the city.
     */
    public void setCity(String value) {
        this.city = value;
    }

    private Date effDate;

    /**
     * Getter for effDate
     *
     * The date the jurisdiction starts to take effect within the tax region.
     */
    public Date getEffDate() {
        return this.effDate;
    }

    /**
     * Setter for effDate
     *
     * The date the jurisdiction starts to take effect within the tax region.
     */
    public void setEffDate(Date value) {
        this.effDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The date the jurisdiction stops to take effect within the tax region.
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The date the jurisdiction stops to take effect within the tax region.
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private String signatureCode;

    /**
     * Getter for signatureCode
     *
     * The signature code of the jurisdiction within the tax region.
     */
    public String getSignatureCode() {
        return this.signatureCode;
    }

    /**
     * Setter for signatureCode
     *
     * The signature code of the jurisdiction within the tax region.
     */
    public void setSignatureCode(String value) {
        this.signatureCode = value;
    }

    private Integer reportLevel;

    /**
     * Getter for reportLevel
     *
     * The level at which this jurisdiction is reported within the tax region.
     */
    public Integer getReportLevel() {
        return this.reportLevel;
    }

    /**
     * Setter for reportLevel
     *
     * The level at which this jurisdiction is reported within the tax region.
     */
    public void setReportLevel(Integer value) {
        this.reportLevel = value;
    }

    private Date createDate;

    /**
     * Getter for createDate
     *
     * The date this jurisdiction was created (UTC).
     */
    public Date getCreateDate() {
        return this.createDate;
    }

    /**
     * Setter for createDate
     *
     * The date this jurisdiction was created (UTC).
     */
    public void setCreateDate(Date value) {
        this.createDate = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * The date this jurisdiction was last modified (UTC).
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * The date this jurisdiction was last modified (UTC).
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    /**
     * Returns a JSON string representation of GlobalDenormalizedJurisModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
