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
 * A Rule Group groups custom rules and determines the order in which they execute.
* Groups execute in ascending position order; every company also has a virtual default group
* (ID 0) which contains all rules that are not assigned to a group.
 */
public class CustomRuleGroupOutputModel {


    private Integer id;

    /**
     * Getter for id
     *
     * Unique integer ID for this group. The default group has ID 0.
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * Setter for id
     *
     * Unique integer ID for this group. The default group has ID 0.
     */
    public void setId(Integer value) {
        this.id = value;
    }

    private Integer companyId;

    /**
     * Getter for companyId
     *
     * The ID of the company this group belongs to.
     */
    public Integer getCompanyId() {
        return this.companyId;
    }

    /**
     * Setter for companyId
     *
     * The ID of the company this group belongs to.
     */
    public void setCompanyId(Integer value) {
        this.companyId = value;
    }

    private String name;

    /**
     * Getter for name
     *
     * The name of the group. Unique within a company.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * The name of the group. Unique within a company.
     */
    public void setName(String value) {
        this.name = value;
    }

    private Integer position;

    /**
     * Getter for position
     *
     * The 1-based position of this group in the company's group execution order.
    * Use the group order endpoint to change it.
     */
    public Integer getPosition() {
        return this.position;
    }

    /**
     * Setter for position
     *
     * The 1-based position of this group in the company's group execution order.
    * Use the group order endpoint to change it.
     */
    public void setPosition(Integer value) {
        this.position = value;
    }

    private Boolean isDefault;

    /**
     * Getter for isDefault
     *
     * Whether this is the default group. The default group cannot be edited or deleted.
     */
    public Boolean getIsDefault() {
        return this.isDefault;
    }

    /**
     * Setter for isDefault
     *
     * Whether this is the default group. The default group cannot be edited or deleted.
     */
    public void setIsDefault(Boolean value) {
        this.isDefault = value;
    }

    /**
     * Returns a JSON string representation of CustomRuleGroupOutputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
