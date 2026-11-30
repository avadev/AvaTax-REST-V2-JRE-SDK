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
 * A flattened model for State Config sourced from the AvaTaxGlobal database.
 */
public class GlobalStateConfigModel {


    private String state;

    /**
     * Getter for state
     *
     * Short name of the state/region. Part of the composite key.
     */
    public String getState() {
        return this.state;
    }

    /**
     * Setter for state
     *
     * Short name of the state/region. Part of the composite key.
     */
    public void setState(String value) {
        this.state = value;
    }

    private String stateName;

    /**
     * Getter for stateName
     *
     * The name of the state/region.
     */
    public String getStateName() {
        return this.stateName;
    }

    /**
     * Setter for stateName
     *
     * The name of the state/region.
     */
    public void setStateName(String value) {
        this.stateName = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * The country (ISO-2) the state/region belongs to. Part of the composite key.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * The country (ISO-2) the state/region belongs to. Part of the composite key.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    private Date effDate;

    /**
     * Getter for effDate
     *
     * The effective date of this configuration. Part of the composite key.
     */
    public Date getEffDate() {
        return this.effDate;
    }

    /**
     * Setter for effDate
     *
     * The effective date of this configuration. Part of the composite key.
     */
    public void setEffDate(Date value) {
        this.effDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The end date of this configuration.
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The end date of this configuration.
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private Boolean hasBoundary;

    /**
     * Getter for hasBoundary
     *
     * Whether the state/region has boundary data.
     */
    public Boolean getHasBoundary() {
        return this.hasBoundary;
    }

    /**
     * Setter for hasBoundary
     *
     * Whether the state/region has boundary data.
     */
    public void setHasBoundary(Boolean value) {
        this.hasBoundary = value;
    }

    private Date createDate;

    /**
     * Getter for createDate
     *
     * The date this record was created (UTC).
     */
    public Date getCreateDate() {
        return this.createDate;
    }

    /**
     * Setter for createDate
     *
     * The date this record was created (UTC).
     */
    public void setCreateDate(Date value) {
        this.createDate = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * The date this record was last modified (UTC).
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * The date this record was last modified (UTC).
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    /**
     * Returns a JSON string representation of GlobalStateConfigModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
