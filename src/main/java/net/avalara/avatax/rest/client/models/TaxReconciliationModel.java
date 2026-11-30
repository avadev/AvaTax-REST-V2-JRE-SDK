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
 * Nested tax-reconciliation input block. Presence of this node signals that the transaction
* should be reconciled against a previously collected tax amount.
 */
public class TaxReconciliationModel {


    private BigDecimal collectedTax;

    /**
     * Getter for collectedTax
     *
     * Tax collected at booking on the original transaction, in the transaction currency.
    * Required whenever this block is present.
     */
    public BigDecimal getCollectedTax() {
        return this.collectedTax;
    }

    /**
     * Setter for collectedTax
     *
     * Tax collected at booking on the original transaction, in the transaction currency.
    * Required whenever this block is present.
     */
    public void setCollectedTax(BigDecimal value) {
        this.collectedTax = value;
    }

    private Date originalTransactionDate;

    /**
     * Getter for originalTransactionDate
     *
     * The original transaction date reported by the caller. Reported and persisted only; does not
    * affect calculation.
     */
    public Date getOriginalTransactionDate() {
        return this.originalTransactionDate;
    }

    /**
     * Setter for originalTransactionDate
     *
     * The original transaction date reported by the caller. Reported and persisted only; does not
    * affect calculation.
     */
    public void setOriginalTransactionDate(Date value) {
        this.originalTransactionDate = value;
    }

    private String originalTransactionCode;

    /**
     * Getter for originalTransactionCode
     *
     * Transaction code of the original transaction being reconciled.
     */
    public String getOriginalTransactionCode() {
        return this.originalTransactionCode;
    }

    /**
     * Setter for originalTransactionCode
     *
     * Transaction code of the original transaction being reconciled.
     */
    public void setOriginalTransactionCode(String value) {
        this.originalTransactionCode = value;
    }

    /**
     * Returns a JSON string representation of TaxReconciliationModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
