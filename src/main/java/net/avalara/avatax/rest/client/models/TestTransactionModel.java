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
 * Request body for the `POST /api/v2/transactions/testrules` endpoint.
*  
* Wraps a standard `CreateTransactionModel` with test settings used to, for example,
* control which rules are evaluated, and an opt-in flag that allows the caller to submit an
* Invoice document type. By default the endpoint refuses Invoice types because test transactions
* must never persist to the document store.
 */
public class TestTransactionModel {


    private CreateTransactionModel createTransactionModel;

    /**
     * Getter for createTransactionModel
     *
     * 
     */
    public CreateTransactionModel getCreateTransactionModel() {
        return this.createTransactionModel;
    }

    /**
     * Setter for createTransactionModel
     *
     * 
     */
    public void setCreateTransactionModel(CreateTransactionModel value) {
        this.createTransactionModel = value;
    }

    private RuleTestSettingsModel ruleTestSettings;

    /**
     * Getter for ruleTestSettings
     *
     * 
     */
    public RuleTestSettingsModel getRuleTestSettings() {
        return this.ruleTestSettings;
    }

    /**
     * Setter for ruleTestSettings
     *
     * 
     */
    public void setRuleTestSettings(RuleTestSettingsModel value) {
        this.ruleTestSettings = value;
    }

    private Boolean allowInvoice;

    /**
     * Getter for allowInvoice
     *
     * Whether to allow the caller to submit an Invoice document type. When `false`
    * (the default), the endpoint returns 400 BadRequest if any Invoice variant is supplied.
    * When `true`, the endpoint converts the Invoice type to its corresponding
    * Order type before calculation and adds an informational warning to the response.
     */
    public Boolean getAllowInvoice() {
        return this.allowInvoice;
    }

    /**
     * Setter for allowInvoice
     *
     * Whether to allow the caller to submit an Invoice document type. When `false`
    * (the default), the endpoint returns 400 BadRequest if any Invoice variant is supplied.
    * When `true`, the endpoint converts the Invoice type to its corresponding
    * Order type before calculation and adds an informational warning to the response.
     */
    public void setAllowInvoice(Boolean value) {
        this.allowInvoice = value;
    }

    /**
     * Returns a JSON string representation of TestTransactionModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
