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
* New groups are added after the company's existing groups; use the group order endpoint to move them.
 */
public class CustomRuleGroupInputModel {


    private String name;

    /**
     * Getter for name
     *
     * The name of the group. Must be unique within a company.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * The name of the group. Must be unique within a company.
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Returns a JSON string representation of CustomRuleGroupInputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
