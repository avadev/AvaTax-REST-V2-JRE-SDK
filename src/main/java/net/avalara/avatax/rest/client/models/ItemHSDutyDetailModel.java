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
 * Represents the JSON pass-through duty quote envelope for an item: a small set of typed, stable
* fields plus the raw quoting/MTCC response body carried verbatim in Avalara.ItemMasterCoreService.Models.v2.ItemHSDutyDetailModel.payload.
 */
public class ItemHSDutyDetailModel {


    private Long itemId;

    /**
     * Getter for itemId
     *
     * The unique ID of the item. Sourced from the URL path, not the request body — callers should
    * not (and per the generated spec, cannot) set this here.
     */
    public Long getItemId() {
        return this.itemId;
    }

    /**
     * Setter for itemId
     *
     * The unique ID of the item. Sourced from the URL path, not the request body — callers should
    * not (and per the generated spec, cannot) set this here.
     */
    public void setItemId(Long value) {
        this.itemId = value;
    }

    private Integer companyId;

    /**
     * Getter for companyId
     *
     * The unique ID of the company. Sourced from the URL path, not the request body — callers
    * should not (and per the generated spec, cannot) set this here.
     */
    public Integer getCompanyId() {
        return this.companyId;
    }

    /**
     * Setter for companyId
     *
     * The unique ID of the company. Sourced from the URL path, not the request body — callers
    * should not (and per the generated spec, cannot) set this here.
     */
    public void setCompanyId(Integer value) {
        this.companyId = value;
    }

    private String countryOfImport;

    /**
     * Getter for countryOfImport
     *
     * The country of import (ISO 3166-1 alpha-2).
     */
    public String getCountryOfImport() {
        return this.countryOfImport;
    }

    /**
     * Setter for countryOfImport
     *
     * The country of import (ISO 3166-1 alpha-2).
     */
    public void setCountryOfImport(String value) {
        this.countryOfImport = value;
    }

    private String countryOfExport;

    /**
     * Getter for countryOfExport
     *
     * The country of export (ISO 3166-1 alpha-2).
     */
    public String getCountryOfExport() {
        return this.countryOfExport;
    }

    /**
     * Setter for countryOfExport
     *
     * The country of export (ISO 3166-1 alpha-2).
     */
    public void setCountryOfExport(String value) {
        this.countryOfExport = value;
    }

    private String countryOfOrigin;

    /**
     * Getter for countryOfOrigin
     *
     * The country of origin (ISO 3166-1 alpha-2).
     */
    public String getCountryOfOrigin() {
        return this.countryOfOrigin;
    }

    /**
     * Setter for countryOfOrigin
     *
     * The country of origin (ISO 3166-1 alpha-2).
     */
    public void setCountryOfOrigin(String value) {
        this.countryOfOrigin = value;
    }

    private Date createdDate;

    /**
     * Getter for createdDate
     *
     * The date this row was first created.
     */
    public Date getCreatedDate() {
        return this.createdDate;
    }

    /**
     * Setter for createdDate
     *
     * The date this row was first created.
     */
    public void setCreatedDate(Date value) {
        this.createdDate = value;
    }

    private HashMap<String, String> payload;

    /**
     * Getter for payload
     *
     * The raw quoting/MTCC duty quote response, carried verbatim. Its internal fields are owned by
    * quoting/MTCC, not IMCS, and are not validated or typed by this service.
     */
    public HashMap<String, String> getPayload() {
        return this.payload;
    }

    /**
     * Setter for payload
     *
     * The raw quoting/MTCC duty quote response, carried verbatim. Its internal fields are owned by
    * quoting/MTCC, not IMCS, and are not validated or typed by this service.
     */
    public void setPayload(HashMap<String, String> value) {
        this.payload = value;
    }

    /**
     * Returns a JSON string representation of ItemHSDutyDetailModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
