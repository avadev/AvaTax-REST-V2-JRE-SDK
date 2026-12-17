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
 * A failed row of a `BulkUpdateItems` call.
 */
public class ItemBulkUpdateErrorModel {


    private Integer rowIndex;

    /**
     * Getter for rowIndex
     *
     * 0-based position of the item in the `items` array.
     */
    public Integer getRowIndex() {
        return this.rowIndex;
    }

    /**
     * Setter for rowIndex
     *
     * 0-based position of the item in the `items` array.
     */
    public void setRowIndex(Integer value) {
        this.rowIndex = value;
    }

    private Long itemId;

    /**
     * Getter for itemId
     *
     * The request value, or the resolved id when the item was found by `itemCode`. Omitted when not known.
     */
    public Long getItemId() {
        return this.itemId;
    }

    /**
     * Setter for itemId
     *
     * The request value, or the resolved id when the item was found by `itemCode`. Omitted when not known.
     */
    public void setItemId(Long value) {
        this.itemId = value;
    }

    private String itemCode;

    /**
     * Getter for itemCode
     *
     * The request value, or the resolved code when the item was found by `itemId`. Omitted when not known.
     */
    public String getItemCode() {
        return this.itemCode;
    }

    /**
     * Setter for itemCode
     *
     * The request value, or the resolved code when the item was found by `itemId`. Omitted when not known.
     */
    public void setItemCode(String value) {
        this.itemCode = value;
    }

    private ArrayList<String> errors;

    /**
     * Getter for errors
     *
     * Error messages for the row.
     */
    public ArrayList<String> getErrors() {
        return this.errors;
    }

    /**
     * Setter for errors
     *
     * Error messages for the row.
     */
    public void setErrors(ArrayList<String> value) {
        this.errors = value;
    }

    private String errorCode;

    /**
     * Getter for errorCode
     *
     * Code of the first error for the row. Known values include `EntityNotFoundError`, `ValueRequiredError`,
    * `InvalidTaxCodeRecommendationStatusUpdate` and `InvalidTaxCodeIdInRecommendationStatusUpdate`.
    * New values may be added at any time, so clients must handle values they do not recognize.
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * Setter for errorCode
     *
     * Code of the first error for the row. Known values include `EntityNotFoundError`, `ValueRequiredError`,
    * `InvalidTaxCodeRecommendationStatusUpdate` and `InvalidTaxCodeIdInRecommendationStatusUpdate`.
    * New values may be added at any time, so clients must handle values they do not recognize.
     */
    public void setErrorCode(String value) {
        this.errorCode = value;
    }

    private String detail;

    /**
     * Getter for detail
     *
     * Human-readable detail: the first error message for the row.
     */
    public String getDetail() {
        return this.detail;
    }

    /**
     * Setter for detail
     *
     * Human-readable detail: the first error message for the row.
     */
    public void setDetail(String value) {
        this.detail = value;
    }

    /**
     * Returns a JSON string representation of ItemBulkUpdateErrorModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
