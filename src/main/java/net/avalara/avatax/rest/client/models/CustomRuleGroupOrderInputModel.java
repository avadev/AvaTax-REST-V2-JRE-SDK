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
 * Model for changing the execution order of custom rule groups
 */
public class CustomRuleGroupOrderInputModel {


    private ArrayList<Integer> ruleGroupOrder;

    /**
     * Getter for ruleGroupOrder
     *
     * The IDs of all of the company's groups in the desired order, including the default group (ID 0), with no duplicates.
     */
    public ArrayList<Integer> getRuleGroupOrder() {
        return this.ruleGroupOrder;
    }

    /**
     * Setter for ruleGroupOrder
     *
     * The IDs of all of the company's groups in the desired order, including the default group (ID 0), with no duplicates.
     */
    public void setRuleGroupOrder(ArrayList<Integer> value) {
        this.ruleGroupOrder = value;
    }

    /**
     * Returns a JSON string representation of CustomRuleGroupOrderInputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
