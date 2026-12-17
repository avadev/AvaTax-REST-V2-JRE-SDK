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
 * A partial item. `itemId` or `itemCode` identifies the item, and at least one of the other fields
* must be supplied with a value; an item with identity only (status only) is a failed row. Omitted, null or
* empty fields are left unchanged, so a field cannot be cleared. Any other field in the object (for example
* `classifications`, `parameters`, `customParameters`, `properties` or an unknown field) is ignored.
 */
public class ItemBulkUpdateItemModel {


    private Long itemId;

    /**
     * Getter for itemId
     *
     * The ID of the existing item to update. Either `itemId` or `itemCode` is required; 0 or omitted
    * means not provided. When both are sent the lookup is by `itemId` and `itemCode` must match the stored code.
     */
    public Long getItemId() {
        return this.itemId;
    }

    /**
     * Setter for itemId
     *
     * The ID of the existing item to update. Either `itemId` or `itemCode` is required; 0 or omitted
    * means not provided. When both are sent the lookup is by `itemId` and `itemCode` must match the stored code.
     */
    public void setItemId(Long value) {
        this.itemId = value;
    }

    private String itemCode;

    /**
     * Getter for itemCode
     *
     * The code of the existing item to update, used when `itemId` is not sent. When both are sent it must
    * match the stored code; this endpoint never renames an item.
     */
    public String getItemCode() {
        return this.itemCode;
    }

    /**
     * Setter for itemCode
     *
     * The code of the existing item to update, used when `itemId` is not sent. When both are sent it must
    * match the stored code; this endpoint never renames an item.
     */
    public void setItemCode(String value) {
        this.itemCode = value;
    }

    private String description;

    /**
     * Getter for description
     *
     * Description of the item. Omitted, null or empty leaves the stored value unchanged.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setter for description
     *
     * Description of the item. Omitted, null or empty leaves the stored value unchanged.
     */
    public void setDescription(String value) {
        this.description = value;
    }

    private String taxCode;

    /**
     * Getter for taxCode
     *
     * Tax code to set. Must be valid for the company. Also keeps the Avalara-system classification of the item
    * in step, as UpdateItem does. With a recommendation status flag set, the item needs `taxCode` or
    * `taxCodeId`; a tax code already stored on the item is not enough.
     */
    public String getTaxCode() {
        return this.taxCode;
    }

    /**
     * Setter for taxCode
     *
     * Tax code to set. Must be valid for the company. Also keeps the Avalara-system classification of the item
    * in step, as UpdateItem does. With a recommendation status flag set, the item needs `taxCode` or
    * `taxCodeId`; a tax code already stored on the item is not enough.
     */
    public void setTaxCode(String value) {
        this.taxCode = value;
    }

    private Integer taxCodeId;

    /**
     * Getter for taxCodeId
     *
     * ID of the tax code to set, as an alternative to `taxCode`. Must be valid for the company; 0 or omitted
    * means not provided. When both are sent they must name the same tax code. Counts as the tax code a
    * recommendation status flag needs.
     */
    public Integer getTaxCodeId() {
        return this.taxCodeId;
    }

    /**
     * Setter for taxCodeId
     *
     * ID of the tax code to set, as an alternative to `taxCode`. Must be valid for the company; 0 or omitted
    * means not provided. When both are sent they must name the same tax code. Counts as the tax code a
    * recommendation status flag needs.
     */
    public void setTaxCodeId(Integer value) {
        this.taxCodeId = value;
    }

    private String itemType;

    /**
     * Getter for itemType
     *
     * Item type.
     */
    public String getItemType() {
        return this.itemType;
    }

    /**
     * Setter for itemType
     *
     * Item type.
     */
    public void setItemType(String value) {
        this.itemType = value;
    }

    private String itemGroup;

    /**
     * Getter for itemGroup
     *
     * Item group.
     */
    public String getItemGroup() {
        return this.itemGroup;
    }

    /**
     * Setter for itemGroup
     *
     * Item group.
     */
    public void setItemGroup(String value) {
        this.itemGroup = value;
    }

    private String category;

    /**
     * Getter for category
     *
     * Category of the item (e.g., "Home > Kitchen > Mugs").
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * Setter for category
     *
     * Category of the item (e.g., "Home > Kitchen > Mugs").
     */
    public void setCategory(String value) {
        this.category = value;
    }

    private String source;

    /**
     * Getter for source
     *
     * Source of the item.
     */
    public String getSource() {
        return this.source;
    }

    /**
     * Setter for source
     *
     * Source of the item.
     */
    public void setSource(String value) {
        this.source = value;
    }

    private String sourceEntityId;

    /**
     * Getter for sourceEntityId
     *
     * Identifier of the item in the source system.
     */
    public String getSourceEntityId() {
        return this.sourceEntityId;
    }

    /**
     * Setter for sourceEntityId
     *
     * Identifier of the item in the source system.
     */
    public void setSourceEntityId(String value) {
        this.sourceEntityId = value;
    }

    /**
     * Returns a JSON string representation of ItemBulkUpdateItemModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
