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
 * Represents a single Avalara permission as a structured object with
* identifier, service, operation, name and description.
 */
public class AuthorizationPermissionModel {


    private Integer permissionId;

    /**
     * Getter for permissionId
     *
     * The unique identifier of this permission.
     */
    public Integer getPermissionId() {
        return this.permissionId;
    }

    /**
     * Setter for permissionId
     *
     * The unique identifier of this permission.
     */
    public void setPermissionId(Integer value) {
        this.permissionId = value;
    }

    private String service;

    /**
     * Getter for service
     *
     * The service that owns this permission (e.g. "AccountSvc").
     */
    public String getService() {
        return this.service;
    }

    /**
     * Setter for service
     *
     * The service that owns this permission (e.g. "AccountSvc").
     */
    public void setService(String value) {
        this.service = value;
    }

    private String operation;

    /**
     * Getter for operation
     *
     * The underlying operation code for this permission (e.g. "PermissionFetch").
    * This is `dbo.Permission.Operation` verbatim, independent of Avalara.AvaTax.AccountServices.Models.v2.AuthorizationPermissionModel.Name.
     */
    public String getOperation() {
        return this.operation;
    }

    /**
     * Setter for operation
     *
     * The underlying operation code for this permission (e.g. "PermissionFetch").
    * This is `dbo.Permission.Operation` verbatim, independent of Avalara.AvaTax.AccountServices.Models.v2.AuthorizationPermissionModel.Name.
     */
    public void setOperation(String value) {
        this.operation = value;
    }

    private String name;

    /**
     * Getter for name
     *
     * The display name of this permission (e.g. "PermissionFetch"). Falls back to
    * Avalara.AvaTax.AccountServices.Models.v2.AuthorizationPermissionModel.Operation when the entity has no separate display name.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * The display name of this permission (e.g. "PermissionFetch"). Falls back to
    * Avalara.AvaTax.AccountServices.Models.v2.AuthorizationPermissionModel.Operation when the entity has no separate display name.
     */
    public void setName(String value) {
        this.name = value;
    }

    private String description;

    /**
     * Getter for description
     *
     * A human-readable description of this permission.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setter for description
     *
     * A human-readable description of this permission.
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Returns a JSON string representation of AuthorizationPermissionModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
