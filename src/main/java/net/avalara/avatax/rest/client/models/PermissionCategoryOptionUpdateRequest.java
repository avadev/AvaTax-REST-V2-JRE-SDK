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
 * Request model for updating a Permission Category Option
 */
public class PermissionCategoryOptionUpdateRequest {


    private String categoryName;

    /**
     * Getter for categoryName
     *
     * Name of the module this option belongs to
     */
    public String getCategoryName() {
        return this.categoryName;
    }

    /**
     * Setter for categoryName
     *
     * Name of the module this option belongs to
     */
    public void setCategoryName(String value) {
        this.categoryName = value;
    }

    private String permissionOption;

    /**
     * Getter for permissionOption
     *
     * The option/tier label within the module (e.g. "View Only", "View & Edit")
     */
    public String getPermissionOption() {
        return this.permissionOption;
    }

    /**
     * Setter for permissionOption
     *
     * The option/tier label within the module (e.g. "View Only", "View & Edit")
     */
    public void setPermissionOption(String value) {
        this.permissionOption = value;
    }

    private HashMap<String, String> metadata;

    /**
     * Getter for metadata
     *
     * Arbitrary structured metadata for this option
     */
    public HashMap<String, String> getMetadata() {
        return this.metadata;
    }

    /**
     * Setter for metadata
     *
     * Arbitrary structured metadata for this option
     */
    public void setMetadata(HashMap<String, String> value) {
        this.metadata = value;
    }

    private String description;

    /**
     * Getter for description
     *
     * The display text that describes what this option grants. Omitted leaves it unchanged.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setter for description
     *
     * The display text that describes what this option grants. Omitted leaves it unchanged.
     */
    public void setDescription(String value) {
        this.description = value;
    }

    private ArrayList<PermissionCategoryOptionPermissionDto> permissions;

    /**
     * Getter for permissions
     *
     * List of permissions to associate with this option. Omitted or null leaves the option's permissions unchanged;
    * an empty list removes all of them; a list replaces them with exactly that list.
     */
    public ArrayList<PermissionCategoryOptionPermissionDto> getPermissions() {
        return this.permissions;
    }

    /**
     * Setter for permissions
     *
     * List of permissions to associate with this option. Omitted or null leaves the option's permissions unchanged;
    * an empty list removes all of them; a list replaces them with exactly that list.
     */
    public void setPermissions(ArrayList<PermissionCategoryOptionPermissionDto> value) {
        this.permissions = value;
    }

    /**
     * Returns a JSON string representation of PermissionCategoryOptionUpdateRequest
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
