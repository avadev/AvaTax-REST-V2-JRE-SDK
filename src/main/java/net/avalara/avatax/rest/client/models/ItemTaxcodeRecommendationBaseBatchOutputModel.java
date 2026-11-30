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
 * One recommended tax code (code, level, and Indix description) for bulk tax code recommendation responses.
 */
public class ItemTaxcodeRecommendationBaseBatchOutputModel {


    private String taxCode;

    /**
     * Getter for taxCode
     *
     * Recommended TaxCode
     */
    public String getTaxCode() {
        return this.taxCode;
    }

    /**
     * Setter for taxCode
     *
     * Recommended TaxCode
     */
    public void setTaxCode(String value) {
        this.taxCode = value;
    }

    private String level;

    /**
     * Getter for level
     *
     * Confidence level of the recommendation (H/M/L)
     */
    public String getLevel() {
        return this.level;
    }

    /**
     * Setter for level
     *
     * Confidence level of the recommendation (H/M/L)
     */
    public void setLevel(String value) {
        this.level = value;
    }

    private String taxCodeDescription;

    /**
     * Getter for taxCodeDescription
     *
     * Recommended TaxCode description (from Indix)
     */
    public String getTaxCodeDescription() {
        return this.taxCodeDescription;
    }

    /**
     * Setter for taxCodeDescription
     *
     * Recommended TaxCode description (from Indix)
     */
    public void setTaxCodeDescription(String value) {
        this.taxCodeDescription = value;
    }

    private String dqLabel;

    /**
     * Getter for dqLabel
     *
     * Data quality label. Returned only to certain clients, with the same value as the item-level dqLabel.
     */
    public String getDqLabel() {
        return this.dqLabel;
    }

    /**
     * Setter for dqLabel
     *
     * Data quality label. Returned only to certain clients, with the same value as the item-level dqLabel.
     */
    public void setDqLabel(String value) {
        this.dqLabel = value;
    }

    private ArrayList<DataQualityIssueModel> dqIssues;

    /**
     * Getter for dqIssues
     *
     * Data quality issues. Returned only to certain clients, with the same values as the item-level dqIssues.
     */
    public ArrayList<DataQualityIssueModel> getDqIssues() {
        return this.dqIssues;
    }

    /**
     * Setter for dqIssues
     *
     * Data quality issues. Returned only to certain clients, with the same values as the item-level dqIssues.
     */
    public void setDqIssues(ArrayList<DataQualityIssueModel> value) {
        this.dqIssues = value;
    }

    private Date modifiedDate;

    /**
     * Getter for modifiedDate
     *
     * When this recommendation response was generated.
    * Returned only to certain clients, with the same value as the item-level modifiedDate.
     */
    public Date getModifiedDate() {
        return this.modifiedDate;
    }

    /**
     * Setter for modifiedDate
     *
     * When this recommendation response was generated.
    * Returned only to certain clients, with the same value as the item-level modifiedDate.
     */
    public void setModifiedDate(Date value) {
        this.modifiedDate = value;
    }

    /**
     * Returns a JSON string representation of ItemTaxcodeRecommendationBaseBatchOutputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
