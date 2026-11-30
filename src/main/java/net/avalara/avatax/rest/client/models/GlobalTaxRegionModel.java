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
 * The tax region model for data sourced from the AvaTaxGlobal database.
 */
public class GlobalTaxRegionModel {


    private Integer taxRegionId;

    /**
     * Getter for taxRegionId
     *
     * The id of the tax region.
     */
    public Integer getTaxRegionId() {
        return this.taxRegionId;
    }

    /**
     * Setter for taxRegionId
     *
     * The id of the tax region.
     */
    public void setTaxRegionId(Integer value) {
        this.taxRegionId = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * Name or ISO 3166 code identifying the country of this tax region.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * Name or ISO 3166 code identifying the country of this tax region.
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

    private String taxRegionName;

    /**
     * Getter for taxRegionName
     *
     * The name of the tax region.
     */
    public String getTaxRegionName() {
        return this.taxRegionName;
    }

    /**
     * Setter for taxRegionName
     *
     * The name of the tax region.
     */
    public void setTaxRegionName(String value) {
        this.taxRegionName = value;
    }

    private String taxRegionSignatureCode;

    /**
     * Getter for taxRegionSignatureCode
     *
     * The tax region signature code.
     */
    public String getTaxRegionSignatureCode() {
        return this.taxRegionSignatureCode;
    }

    /**
     * Setter for taxRegionSignatureCode
     *
     * The tax region signature code.
     */
    public void setTaxRegionSignatureCode(String value) {
        this.taxRegionSignatureCode = value;
    }

    private Date effDate;

    /**
     * Getter for effDate
     *
     * The date this tax region starts to take effect.
     */
    public Date getEffDate() {
        return this.effDate;
    }

    /**
     * Setter for effDate
     *
     * The date this tax region starts to take effect.
     */
    public void setEffDate(Date value) {
        this.effDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The date this tax region stops to take effect.
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The date this tax region stops to take effect.
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private Date createDate;

    /**
     * Getter for createDate
     *
     * The date this tax region was created (UTC).
     */
    public Date getCreateDate() {
        return this.createDate;
    }

    /**
     * Setter for createDate
     *
     * The date this tax region was created (UTC).
     */
    public void setCreateDate(Date value) {
        this.createDate = value;
    }

    private ArrayList<GlobalDenormalizedJurisModel> jurisdictions;

    /**
     * Getter for jurisdictions
     *
     * List of jurisdictions associated with this tax region. Only populated when
    * `$include=Jurisdictions` is requested.
     */
    public ArrayList<GlobalDenormalizedJurisModel> getJurisdictions() {
        return this.jurisdictions;
    }

    /**
     * Setter for jurisdictions
     *
     * List of jurisdictions associated with this tax region. Only populated when
    * `$include=Jurisdictions` is requested.
     */
    public void setJurisdictions(ArrayList<GlobalDenormalizedJurisModel> value) {
        this.jurisdictions = value;
    }

    /**
     * Returns a JSON string representation of GlobalTaxRegionModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
