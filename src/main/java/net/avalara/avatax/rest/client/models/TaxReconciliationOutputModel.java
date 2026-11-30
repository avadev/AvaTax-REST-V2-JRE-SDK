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
 * Nested tax-reconciliation response block. Returned whenever the request carried a
* Avalara.AvaTax.AccountServices.Models.Actions.TaxReconciliationModel.
 */
public class TaxReconciliationOutputModel {


    private BigDecimal collectedTax;

    /**
     * Getter for collectedTax
     *
     * Tax collected at booking on the original transaction, echoed from the request.
     */
    public BigDecimal getCollectedTax() {
        return this.collectedTax;
    }

    /**
     * Setter for collectedTax
     *
     * Tax collected at booking on the original transaction, echoed from the request.
     */
    public void setCollectedTax(BigDecimal value) {
        this.collectedTax = value;
    }

    private BigDecimal calculatedTax;

    /**
     * Getter for calculatedTax
     *
     * Response-only tax the engine calculated for the reconciled transaction. Derived at
    * response-build time; not persisted.
     */
    public BigDecimal getCalculatedTax() {
        return this.calculatedTax;
    }

    /**
     * Setter for calculatedTax
     *
     * Response-only tax the engine calculated for the reconciled transaction. Derived at
    * response-build time; not persisted.
     */
    public void setCalculatedTax(BigDecimal value) {
        this.calculatedTax = value;
    }

    private BigDecimal finalTaxToRemit;

    /**
     * Getter for finalTaxToRemit
     *
     * Response-only final tax amount to remit, chosen per Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.finalTaxBasis.
    * Derived at response-build time; not persisted.
     */
    public BigDecimal getFinalTaxToRemit() {
        return this.finalTaxToRemit;
    }

    /**
     * Setter for finalTaxToRemit
     *
     * Response-only final tax amount to remit, chosen per Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.finalTaxBasis.
    * Derived at response-build time; not persisted.
     */
    public void setFinalTaxToRemit(BigDecimal value) {
        this.finalTaxToRemit = value;
    }

    private TaxBasis finalTaxBasis;

    /**
     * Getter for finalTaxBasis
     *
     * The basis on which Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.finalTaxToRemit was chosen.
     */
    public TaxBasis getFinalTaxBasis() {
        return this.finalTaxBasis;
    }

    /**
     * Setter for finalTaxBasis
     *
     * The basis on which Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.finalTaxToRemit was chosen.
     */
    public void setFinalTaxBasis(TaxBasis value) {
        this.finalTaxBasis = value;
    }

    private BigDecimal taxVariance;

    /**
     * Getter for taxVariance
     *
     * The absolute difference between Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.calculatedTax and Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.collectedTax.
     */
    public BigDecimal getTaxVariance() {
        return this.taxVariance;
    }

    /**
     * Setter for taxVariance
     *
     * The absolute difference between Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.calculatedTax and Avalara.AvaTax.AccountServices.Models.v2.TaxReconciliationOutputModel.collectedTax.
     */
    public void setTaxVariance(BigDecimal value) {
        this.taxVariance = value;
    }

    private Date originalTransactionDate;

    /**
     * Getter for originalTransactionDate
     *
     * The original transaction date reported by the caller, echoed from the request. Reported and
    * persisted only; does not affect calculation.
     */
    public Date getOriginalTransactionDate() {
        return this.originalTransactionDate;
    }

    /**
     * Setter for originalTransactionDate
     *
     * The original transaction date reported by the caller, echoed from the request. Reported and
    * persisted only; does not affect calculation.
     */
    public void setOriginalTransactionDate(Date value) {
        this.originalTransactionDate = value;
    }

    private String originalTransactionCode;

    /**
     * Getter for originalTransactionCode
     *
     * Transaction code of the original transaction being reconciled, echoed from the request.
     */
    public String getOriginalTransactionCode() {
        return this.originalTransactionCode;
    }

    /**
     * Setter for originalTransactionCode
     *
     * Transaction code of the original transaction being reconciled, echoed from the request.
     */
    public void setOriginalTransactionCode(String value) {
        this.originalTransactionCode = value;
    }

    private String varianceResolutionReason;

    /**
     * Getter for varianceResolutionReason
     *
     * Human-readable explanation of the variance-resolution decision.
     */
    public String getVarianceResolutionReason() {
        return this.varianceResolutionReason;
    }

    /**
     * Setter for varianceResolutionReason
     *
     * Human-readable explanation of the variance-resolution decision.
     */
    public void setVarianceResolutionReason(String value) {
        this.varianceResolutionReason = value;
    }

    /**
     * Returns a JSON string representation of TaxReconciliationOutputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
