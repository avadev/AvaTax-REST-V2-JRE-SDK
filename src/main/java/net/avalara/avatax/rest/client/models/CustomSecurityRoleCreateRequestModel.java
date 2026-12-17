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
 * Request model for creating a custom security role
 */
public class CustomSecurityRoleCreateRequestModel {


    private String accountId;

    /**
     * Getter for accountId
     *
     * Account ID this custom security role belongs to
     */
    public String getAccountId() {
        return this.accountId;
    }

    /**
     * Setter for accountId
     *
     * Account ID this custom security role belongs to
     */
    public void setAccountId(String value) {
        this.accountId = value;
    }

    private String name;

    /**
     * Getter for name
     *
     * Name of the custom security role
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * Name of the custom security role
     */
    public void setName(String value) {
        this.name = value;
    }

    private String description;

    /**
     * Getter for description
     *
     * Description of the custom security role
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setter for description
     *
     * Description of the custom security role
     */
    public void setDescription(String value) {
        this.description = value;
    }

    private ArrayList<String> permissionCategoryOptionIds;

    /**
     * Getter for permissionCategoryOptionIds
     *
     * IDs of the permission category options this custom security role uses. The role's permissions are the
    * permissions of these options, as they are now and as they change.
     */
    public ArrayList<String> getPermissionCategoryOptionIds() {
        return this.permissionCategoryOptionIds;
    }

    /**
     * Setter for permissionCategoryOptionIds
     *
     * IDs of the permission category options this custom security role uses. The role's permissions are the
    * permissions of these options, as they are now and as they change.
     */
    public void setPermissionCategoryOptionIds(ArrayList<String> value) {
        this.permissionCategoryOptionIds = value;
    }

    private ArrayList<CustomSecurityRolePermissionModel> permissions;

    /**
     * Getter for permissions
     *
     * No longer supported: send Avalara.AvaTax.AccountServices.Models.v2.CustomSecurityRoleCreateRequestModel.PermissionCategoryOptionIds instead. A request that has this
    * field is rejected. It is only here so the request can be told what to send instead of the field being
    * ignored without a word.
     */
    public ArrayList<CustomSecurityRolePermissionModel> getPermissions() {
        return this.permissions;
    }

    /**
     * Setter for permissions
     *
     * No longer supported: send Avalara.AvaTax.AccountServices.Models.v2.CustomSecurityRoleCreateRequestModel.PermissionCategoryOptionIds instead. A request that has this
    * field is rejected. It is only here so the request can be told what to send instead of the field being
    * ignored without a word.
     */
    public void setPermissions(ArrayList<CustomSecurityRolePermissionModel> value) {
        this.permissions = value;
    }

    /**
     * Returns a JSON string representation of CustomSecurityRoleCreateRequestModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
