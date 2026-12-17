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
 * Represents the scheduling options of a single node in a custom rule, used to guide selection of the node's `run` policy.
*  
* Each list contains execution step names, the same names used by `executionPlan[].step`, listed in order of execution.
* `validSteps` is always a subset of `possibleSteps`, which is always a subset of `executableSteps`.
*  
* Step names are not `run` policy names. Each `run` policy corresponds to the following steps:
* - `OnRequest`: `OnRequest`
* - `AfterAddressValidation`: `AfterAddressValidation`
* - `AfterProfile`: `AfterSourcing`
* - `AfterCalc`: `AfterDetails`, `OnResponse`
* - `AfterSave`: `OnResponse`
*  
* A `run` policy can be selected for the node without a scheduling error when any of its steps is listed in `validSteps`.
*  
* If the rule cannot be scheduled (for example, due to conflicting `run` policies), these lists are still returned
* on a best-effort basis alongside the validation error.
 */
public class CustomRuleValidationNodeModel {


    private String node;

    /**
     * Getter for node
     *
     * The identifier of the condition or action node these options describe.
     */
    public String getNode() {
        return this.node;
    }

    /**
     * Setter for node
     *
     * The identifier of the condition or action node these options describe.
     */
    public void setNode(String value) {
        this.node = value;
    }

    private ArrayList<String> executableSteps;

    /**
     * Getter for executableSteps
     *
     * The steps this node's own contents allow it to execute in, ignoring its position in the rule and its own `run` policy.
     */
    public ArrayList<String> getExecutableSteps() {
        return this.executableSteps;
    }

    /**
     * Setter for executableSteps
     *
     * The steps this node's own contents allow it to execute in, ignoring its position in the rule and its own `run` policy.
     */
    public void setExecutableSteps(ArrayList<String> value) {
        this.executableSteps = value;
    }

    private ArrayList<String> possibleSteps;

    /**
     * Getter for possibleSteps
     *
     * The steps this node may be scheduled in within the rule if no node in the rule had a `run` policy.
    * Steps listed here but not in `validSteps` require changing the `run` policy of another node first.
     */
    public ArrayList<String> getPossibleSteps() {
        return this.possibleSteps;
    }

    /**
     * Setter for possibleSteps
     *
     * The steps this node may be scheduled in within the rule if no node in the rule had a `run` policy.
    * Steps listed here but not in `validSteps` require changing the `run` policy of another node first.
     */
    public void setPossibleSteps(ArrayList<String> value) {
        this.possibleSteps = value;
    }

    private ArrayList<String> validSteps;

    /**
     * Getter for validSteps
     *
     * The steps this node may be scheduled in within the rule, respecting the `run` policies of other nodes but ignoring its own.
    * Setting the node's `run` policy to one allowing any of these steps will not produce a scheduling error.
     */
    public ArrayList<String> getValidSteps() {
        return this.validSteps;
    }

    /**
     * Setter for validSteps
     *
     * The steps this node may be scheduled in within the rule, respecting the `run` policies of other nodes but ignoring its own.
    * Setting the node's `run` policy to one allowing any of these steps will not produce a scheduling error.
     */
    public void setValidSteps(ArrayList<String> value) {
        this.validSteps = value;
    }

    /**
     * Returns a JSON string representation of CustomRuleValidationNodeModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
