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
 * Settings used by the Test Transaction endpoint to control which rules execute on a single
* test transaction. The default values correspond to executing all production rules exactly
* the same way they would execute on a real transaction.
 */
public class RuleTestSettingsModel {


    private Boolean includeAdvancedRules;

    /**
     * Getter for includeAdvancedRules
     *
     * Whether to execute legacy Advanced Rules on this test transaction. Defaults to `true`.
     */
    public Boolean getIncludeAdvancedRules() {
        return this.includeAdvancedRules;
    }

    /**
     * Setter for includeAdvancedRules
     *
     * Whether to execute legacy Advanced Rules on this test transaction. Defaults to `true`.
     */
    public void setIncludeAdvancedRules(Boolean value) {
        this.includeAdvancedRules = value;
    }

    private ArrayList<Integer> excludeCustomRuleIds;

    /**
     * Getter for excludeCustomRuleIds
     *
     * Force the Custom Rules with the given IDs to be skipped on this transaction regardless
    * of their draft status or filtering thereof. Higher priority than `includeCustomRuleIds`.
     */
    public ArrayList<Integer> getExcludeCustomRuleIds() {
        return this.excludeCustomRuleIds;
    }

    /**
     * Setter for excludeCustomRuleIds
     *
     * Force the Custom Rules with the given IDs to be skipped on this transaction regardless
    * of their draft status or filtering thereof. Higher priority than `includeCustomRuleIds`.
     */
    public void setExcludeCustomRuleIds(ArrayList<Integer> value) {
        this.excludeCustomRuleIds = value;
    }

    private ArrayList<Integer> includeCustomRuleIds;

    /**
     * Getter for includeCustomRuleIds
     *
     * Force the Custom Rules with the given IDs to execute on this transaction regardless of
    * their draft status or filtering thereof.
     */
    public ArrayList<Integer> getIncludeCustomRuleIds() {
        return this.includeCustomRuleIds;
    }

    /**
     * Setter for includeCustomRuleIds
     *
     * Force the Custom Rules with the given IDs to execute on this transaction regardless of
    * their draft status or filtering thereof.
     */
    public void setIncludeCustomRuleIds(ArrayList<Integer> value) {
        this.includeCustomRuleIds = value;
    }

    private Boolean includeEnabledCustomRules;

    /**
     * Getter for includeEnabledCustomRules
     *
     * Whether to execute Custom Rules that are enabled (not marked as draft) for live transactions. Defaults to `true`.
     */
    public Boolean getIncludeEnabledCustomRules() {
        return this.includeEnabledCustomRules;
    }

    /**
     * Setter for includeEnabledCustomRules
     *
     * Whether to execute Custom Rules that are enabled (not marked as draft) for live transactions. Defaults to `true`.
     */
    public void setIncludeEnabledCustomRules(Boolean value) {
        this.includeEnabledCustomRules = value;
    }

    private Boolean includeDraftCustomRules;

    /**
     * Getter for includeDraftCustomRules
     *
     * Whether to execute Custom Rules marked as draft. Defaults to `false`.
     */
    public Boolean getIncludeDraftCustomRules() {
        return this.includeDraftCustomRules;
    }

    /**
     * Setter for includeDraftCustomRules
     *
     * Whether to execute Custom Rules marked as draft. Defaults to `false`.
     */
    public void setIncludeDraftCustomRules(Boolean value) {
        this.includeDraftCustomRules = value;
    }

    /**
     * Returns a JSON string representation of RuleTestSettingsModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
