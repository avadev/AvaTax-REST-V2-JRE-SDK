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
 * The tax rate model for data sourced from the AvaTaxGlobal database.
 */
public class GlobalTaxRateModel {


    private Integer taxRateId;

    /**
     * Getter for taxRateId
     *
     * The unique id of the rate.
     */
    public Integer getTaxRateId() {
        return this.taxRateId;
    }

    /**
     * Setter for taxRateId
     *
     * The unique id of the rate.
     */
    public void setTaxRateId(Integer value) {
        this.taxRateId = value;
    }

    private BigDecimal rate;

    /**
     * Getter for rate
     *
     * The tax rate.
     */
    public BigDecimal getRate() {
        return this.rate;
    }

    /**
     * Setter for rate
     *
     * The tax rate.
     */
    public void setRate(BigDecimal value) {
        this.rate = value;
    }

    private Integer jurisdictionId;

    /**
     * Getter for jurisdictionId
     *
     * The id of the jurisdiction.
     */
    public Integer getJurisdictionId() {
        return this.jurisdictionId;
    }

    /**
     * Setter for jurisdictionId
     *
     * The id of the jurisdiction.
     */
    public void setJurisdictionId(Integer value) {
        this.jurisdictionId = value;
    }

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

    private Date effDate;

    /**
     * Getter for effDate
     *
     * The date this rate starts to take effect.
     */
    public Date getEffDate() {
        return this.effDate;
    }

    /**
     * Setter for effDate
     *
     * The date this rate starts to take effect.
     */
    public void setEffDate(Date value) {
        this.effDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The date this rate is no longer active.
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The date this rate is no longer active.
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private String rateTypeId;

    /**
     * Getter for rateTypeId
     *
     * The rate type.
     */
    public String getRateTypeId() {
        return this.rateTypeId;
    }

    /**
     * Setter for rateTypeId
     *
     * The rate type.
     */
    public void setRateTypeId(String value) {
        this.rateTypeId = value;
    }

    private String taxTypeId;

    /**
     * Getter for taxTypeId
     *
     * The tax type.
     */
    public String getTaxTypeId() {
        return this.taxTypeId;
    }

    /**
     * Setter for taxTypeId
     *
     * The tax type.
     */
    public void setTaxTypeId(String value) {
        this.taxTypeId = value;
    }

    private String taxName;

    /**
     * Getter for taxName
     *
     * The name of the tax.
     */
    public String getTaxName() {
        return this.taxName;
    }

    /**
     * Setter for taxName
     *
     * The name of the tax.
     */
    public void setTaxName(String value) {
        this.taxName = value;
    }

    private Long unitOfBasisId;

    /**
     * Getter for unitOfBasisId
     *
     * The unit of basis.
     */
    public Long getUnitOfBasisId() {
        return this.unitOfBasisId;
    }

    /**
     * Setter for unitOfBasisId
     *
     * The unit of basis.
     */
    public void setUnitOfBasisId(Long value) {
        this.unitOfBasisId = value;
    }

    private Integer rateTypeTaxTypeMappingId;

    /**
     * Getter for rateTypeTaxTypeMappingId
     *
     * The rate type tax type mapping id.
     */
    public Integer getRateTypeTaxTypeMappingId() {
        return this.rateTypeTaxTypeMappingId;
    }

    /**
     * Setter for rateTypeTaxTypeMappingId
     *
     * The rate type tax type mapping id.
     */
    public void setRateTypeTaxTypeMappingId(Integer value) {
        this.rateTypeTaxTypeMappingId = value;
    }

    private Date createDate;

    /**
     * Getter for createDate
     *
     * The date this rate was created (UTC).
     */
    public Date getCreateDate() {
        return this.createDate;
    }

    /**
     * Setter for createDate
     *
     * The date this rate was created (UTC).
     */
    public void setCreateDate(Date value) {
        this.createDate = value;
    }

    private String source;

    /**
     * Getter for source
     *
     * The source.
     */
    public String getSource() {
        return this.source;
    }

    /**
     * Setter for source
     *
     * The source.
     */
    public void setSource(String value) {
        this.source = value;
    }

    private String currencyCode;

    /**
     * Getter for currencyCode
     *
     * The currency code.
     */
    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     * Setter for currencyCode
     *
     * The currency code.
     */
    public void setCurrencyCode(String value) {
        this.currencyCode = value;
    }

    private Integer uomId;

    /**
     * Getter for uomId
     *
     * The unit of measure id.
     */
    public Integer getUomId() {
        return this.uomId;
    }

    /**
     * Setter for uomId
     *
     * The unit of measure id.
     */
    public void setUomId(Integer value) {
        this.uomId = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * The date this rate was last modified (UTC).
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * The date this rate was last modified (UTC).
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * The country (ISO-2) of the tax region this rate belongs to. Not a column on TaxRate itself;
    * projected via a join to TaxRegion so callers can scope results with $filter=Country eq 'CA'.
    * AvaTaxGlobal is not Canada-only, so this is null only if the referenced tax region is missing.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * The country (ISO-2) of the tax region this rate belongs to. Not a column on TaxRate itself;
    * projected via a join to TaxRegion so callers can scope results with $filter=Country eq 'CA'.
    * AvaTaxGlobal is not Canada-only, so this is null only if the referenced tax region is missing.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    /**
     * Returns a JSON string representation of GlobalTaxRateModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
