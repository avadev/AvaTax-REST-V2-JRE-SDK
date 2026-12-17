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
 * Response DTO for Permission Category Option that includes associated permissions
* This is used for API responses that need the full permission category option with its permissions
 */
public class PermissionCategoryOptionResponseDto {


    private String permissionCategoryOptionId;

    /**
     * Getter for permissionCategoryOptionId
     *
     * The fixed key of the permission category option, such as "transaction_read"
     */
    public String getPermissionCategoryOptionId() {
        return this.permissionCategoryOptionId;
    }

    /**
     * Setter for permissionCategoryOptionId
     *
     * The fixed key of the permission category option, such as "transaction_read"
     */
    public void setPermissionCategoryOptionId(String value) {
        this.permissionCategoryOptionId = value;
    }

    private String categoryName;

    /**
     * Getter for categoryName
     *
     * The module this option belongs to (e.g. "Transactions"). Shared across every option row for the same module.
     */
    public String getCategoryName() {
        return this.categoryName;
    }

    /**
     * Setter for categoryName
     *
     * The module this option belongs to (e.g. "Transactions"). Shared across every option row for the same module.
     */
    public void setCategoryName(String value) {
        this.categoryName = value;
    }

    private String permissionOption;

    /**
     * Getter for permissionOption
     *
     * The option/tier label within the module (e.g. "View Only", "View & Edit", "Full Access").
     */
    public String getPermissionOption() {
        return this.permissionOption;
    }

    /**
     * Setter for permissionOption
     *
     * The option/tier label within the module (e.g. "View Only", "View & Edit", "Full Access").
     */
    public void setPermissionOption(String value) {
        this.permissionOption = value;
    }

    private HashMap<String, String> metadata;

    /**
     * Getter for metadata
     *
     * Arbitrary structured metadata for this option.
     */
    public HashMap<String, String> getMetadata() {
        return this.metadata;
    }

    /**
     * Setter for metadata
     *
     * Arbitrary structured metadata for this option.
     */
    public void setMetadata(HashMap<String, String> value) {
        this.metadata = value;
    }

    private String description;

    /**
     * Getter for description
     *
     * The display text that describes what this option grants.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setter for description
     *
     * The display text that describes what this option grants.
     */
    public void setDescription(String value) {
        this.description = value;
    }

    private ArrayList<PermissionCategoryOptionPermissionDto> permissions;

    /**
     * Getter for permissions
     *
     * List of permissions associated with this category option
    * NOTE: This property does NOT exist in the database entity (EntityPermissionCategoryOption)
    * It is populated by joining with the Permission table via dbo.PermissionCategoryOptionMatrix
     */
    public ArrayList<PermissionCategoryOptionPermissionDto> getPermissions() {
        return this.permissions;
    }

    /**
     * Setter for permissions
     *
     * List of permissions associated with this category option
    * NOTE: This property does NOT exist in the database entity (EntityPermissionCategoryOption)
    * It is populated by joining with the Permission table via dbo.PermissionCategoryOptionMatrix
     */
    public void setPermissions(ArrayList<PermissionCategoryOptionPermissionDto> value) {
        this.permissions = value;
    }

    /**
     * Returns a JSON string representation of PermissionCategoryOptionResponseDto
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
