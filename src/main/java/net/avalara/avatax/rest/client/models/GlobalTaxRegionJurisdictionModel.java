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
 * The tax region jurisdiction model for data sourced from the AvaTaxGlobal database.
 */
public class GlobalTaxRegionJurisdictionModel {


    private Integer jurisdictionId;

    /**
     * Getter for jurisdictionId
     *
     * The id of the jurisdiction. Part of the composite key.
     */
    public Integer getJurisdictionId() {
        return this.jurisdictionId;
    }

    /**
     * Setter for jurisdictionId
     *
     * The id of the jurisdiction. Part of the composite key.
     */
    public void setJurisdictionId(Integer value) {
        this.jurisdictionId = value;
    }

    private Integer taxRegionId;

    /**
     * Getter for taxRegionId
     *
     * The id of the tax region. Part of the composite key.
     */
    public Integer getTaxRegionId() {
        return this.taxRegionId;
    }

    /**
     * Setter for taxRegionId
     *
     * The id of the tax region. Part of the composite key.
     */
    public void setTaxRegionId(Integer value) {
        this.taxRegionId = value;
    }

    private Date effDate;

    /**
     * Getter for effDate
     *
     * The date this tax region jurisdiction starts to take effect. Part of the composite key.
     */
    public Date getEffDate() {
        return this.effDate;
    }

    /**
     * Setter for effDate
     *
     * The date this tax region jurisdiction starts to take effect. Part of the composite key.
     */
    public void setEffDate(Date value) {
        this.effDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The date this tax region jurisdiction stops to take effect.
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The date this tax region jurisdiction stops to take effect.
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private String signatureCode;

    /**
     * Getter for signatureCode
     *
     * The signature code of this tax region jurisdiction relationship.
     */
    public String getSignatureCode() {
        return this.signatureCode;
    }

    /**
     * Setter for signatureCode
     *
     * The signature code of this tax region jurisdiction relationship.
     */
    public void setSignatureCode(String value) {
        this.signatureCode = value;
    }

    private Integer reportLevel;

    /**
     * Getter for reportLevel
     *
     * The report level of this tax region jurisdiction relationship.
     */
    public Integer getReportLevel() {
        return this.reportLevel;
    }

    /**
     * Setter for reportLevel
     *
     * The report level of this tax region jurisdiction relationship.
     */
    public void setReportLevel(Integer value) {
        this.reportLevel = value;
    }

    private Date createDate;

    /**
     * Getter for createDate
     *
     * The date this tax region jurisdiction was created (UTC).
     */
    public Date getCreateDate() {
        return this.createDate;
    }

    /**
     * Setter for createDate
     *
     * The date this tax region jurisdiction was created (UTC).
     */
    public void setCreateDate(Date value) {
        this.createDate = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * The date this tax region jurisdiction was last modified (UTC).
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * The date this tax region jurisdiction was last modified (UTC).
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * The country (ISO-2) of the tax region this relationship belongs to. Not a column on
    * TaxRegionJurisdiction itself; projected via a join to TaxRegion so callers can scope results
    * with $filter=Country eq 'CA'. AvaTaxGlobal is not Canada-only, so this is null only if the
    * referenced tax region is missing.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * The country (ISO-2) of the tax region this relationship belongs to. Not a column on
    * TaxRegionJurisdiction itself; projected via a join to TaxRegion so callers can scope results
    * with $filter=Country eq 'CA'. AvaTaxGlobal is not Canada-only, so this is null only if the
    * referenced tax region is missing.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    /**
     * Returns a JSON string representation of GlobalTaxRegionJurisdictionModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
