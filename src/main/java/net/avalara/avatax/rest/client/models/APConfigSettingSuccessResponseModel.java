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
 * AP Config Setting Response Model
 */
public class APConfigSettingSuccessResponseModel {


    private Long ruleId;

    /**
     * Getter for ruleId
     *
     * The Rule Id
     */
    public Long getRuleId() {
        return this.ruleId;
    }

    /**
     * Setter for ruleId
     *
     * The Rule Id
     */
    public void setRuleId(Long value) {
        this.ruleId = value;
    }

    private Integer companyId;

    /**
     * Getter for companyId
     *
     * CompanyId to which the rule belongs
     */
    public Integer getCompanyId() {
        return this.companyId;
    }

    /**
     * Setter for companyId
     *
     * CompanyId to which the rule belongs
     */
    public void setCompanyId(Integer value) {
        this.companyId = value;
    }

    private TaxProfileMetaDataModel meta;

    /**
     * Getter for meta
     *
     * 
     */
    public TaxProfileMetaDataModel getMeta() {
        return this.meta;
    }

    /**
     * Setter for meta
     *
     * 
     */
    public void setMeta(TaxProfileMetaDataModel value) {
        this.meta = value;
    }

    private BigDecimal amount;

    /**
     * Getter for amount
     *
     * The Amount Threshold To Ignore Transaction
    * Stored, but ignored for non-US rules.
     */
    public BigDecimal getAmount() {
        return this.amount;
    }

    /**
     * Setter for amount
     *
     * The Amount Threshold To Ignore Transaction
    * Stored, but ignored for non-US rules.
     */
    public void setAmount(BigDecimal value) {
        this.amount = value;
    }

    private BigDecimal amountToMarkForReview;

    /**
     * Getter for amountToMarkForReview
     *
     * The Amount Threshold To Mark Transaction For Manual Review
    * Stored, but ignored for non-US rules.
     */
    public BigDecimal getAmountToMarkForReview() {
        return this.amountToMarkForReview;
    }

    /**
     * Setter for amountToMarkForReview
     *
     * The Amount Threshold To Mark Transaction For Manual Review
    * Stored, but ignored for non-US rules.
     */
    public void setAmountToMarkForReview(BigDecimal value) {
        this.amountToMarkForReview = value;
    }

    private Boolean ignoreThresholdWhenVCTZero;

    /**
     * Getter for ignoreThresholdWhenVCTZero
     *
     * Ignore threshold when Vendor Charged Tax is zero
    * Stored, but ignored for non-US rules.
     */
    public Boolean getIgnoreThresholdWhenVCTZero() {
        return this.ignoreThresholdWhenVCTZero;
    }

    /**
     * Setter for ignoreThresholdWhenVCTZero
     *
     * Ignore threshold when Vendor Charged Tax is zero
    * Stored, but ignored for non-US rules.
     */
    public void setIgnoreThresholdWhenVCTZero(Boolean value) {
        this.ignoreThresholdWhenVCTZero = value;
    }

    private BigDecimal varianceForIgnore;

    /**
     * Getter for varianceForIgnore
     *
     * The Variance For Ignore
     */
    public BigDecimal getVarianceForIgnore() {
        return this.varianceForIgnore;
    }

    /**
     * Setter for varianceForIgnore
     *
     * The Variance For Ignore
     */
    public void setVarianceForIgnore(BigDecimal value) {
        this.varianceForIgnore = value;
    }

    private BigDecimal varianceForAccrue;

    /**
     * Getter for varianceForAccrue
     *
     * The Variance For Accrue
     */
    public BigDecimal getVarianceForAccrue() {
        return this.varianceForAccrue;
    }

    /**
     * Setter for varianceForAccrue
     *
     * The Variance For Accrue
     */
    public void setVarianceForAccrue(BigDecimal value) {
        this.varianceForAccrue = value;
    }

    private BigDecimal variancePercent;

    /**
     * Getter for variancePercent
     *
     * The Variance Percent
    * Stored, but ignored for non-US rules.
     */
    public BigDecimal getVariancePercent() {
        return this.variancePercent;
    }

    /**
     * Setter for variancePercent
     *
     * The Variance Percent
    * Stored, but ignored for non-US rules.
     */
    public void setVariancePercent(BigDecimal value) {
        this.variancePercent = value;
    }

    private ApConfigToleranceType apConfigToleranceType;

    /**
     * Getter for apConfigToleranceType
     *
     * The Ap Config Tolerance Type
    * BATCH or REALTIME
     */
    public ApConfigToleranceType getApConfigToleranceType() {
        return this.apConfigToleranceType;
    }

    /**
     * Setter for apConfigToleranceType
     *
     * The Ap Config Tolerance Type
    * BATCH or REALTIME
     */
    public void setApConfigToleranceType(ApConfigToleranceType value) {
        this.apConfigToleranceType = value;
    }

    private TaxVarianceThresholdType taxVarianceThresholdType;

    /**
     * Getter for taxVarianceThresholdType
     *
     * How the variance is compared with the thresholds: Amount (default), Percentage,
    * AmountAndPercentage (a step applies when the variance is within both its amount and percentage limits)
    * or AmountOrPercentage (a step applies when the variance is within either limit). The percentage is the
    * variance as a percentage of the calculated tax. For the last two types, each step that is set needs both its
    * amount and its percentage.
     */
    public TaxVarianceThresholdType getTaxVarianceThresholdType() {
        return this.taxVarianceThresholdType;
    }

    /**
     * Setter for taxVarianceThresholdType
     *
     * How the variance is compared with the thresholds: Amount (default), Percentage,
    * AmountAndPercentage (a step applies when the variance is within both its amount and percentage limits)
    * or AmountOrPercentage (a step applies when the variance is within either limit). The percentage is the
    * variance as a percentage of the calculated tax. For the last two types, each step that is set needs both its
    * amount and its percentage.
     */
    public void setTaxVarianceThresholdType(TaxVarianceThresholdType value) {
        this.taxVarianceThresholdType = value;
    }

    private BigDecimal payAsBilledNoAccrual;

    /**
     * Getter for payAsBilledNoAccrual
     *
     * Pay Billed Do Not Accrue
     */
    public BigDecimal getPayAsBilledNoAccrual() {
        return this.payAsBilledNoAccrual;
    }

    /**
     * Setter for payAsBilledNoAccrual
     *
     * Pay Billed Do Not Accrue
     */
    public void setPayAsBilledNoAccrual(BigDecimal value) {
        this.payAsBilledNoAccrual = value;
    }

    private BigDecimal payAsBilledNoAccrualPercent;

    /**
     * Getter for payAsBilledNoAccrualPercent
     *
     * Pay Billed Do Not Accrue Percent
     */
    public BigDecimal getPayAsBilledNoAccrualPercent() {
        return this.payAsBilledNoAccrualPercent;
    }

    /**
     * Setter for payAsBilledNoAccrualPercent
     *
     * Pay Billed Do Not Accrue Percent
     */
    public void setPayAsBilledNoAccrualPercent(BigDecimal value) {
        this.payAsBilledNoAccrualPercent = value;
    }

    private BigDecimal payAsBilledAccrueUndercharge;

    /**
     * Getter for payAsBilledAccrueUndercharge
     *
     * Pay Billed Accrue
     */
    public BigDecimal getPayAsBilledAccrueUndercharge() {
        return this.payAsBilledAccrueUndercharge;
    }

    /**
     * Setter for payAsBilledAccrueUndercharge
     *
     * Pay Billed Accrue
     */
    public void setPayAsBilledAccrueUndercharge(BigDecimal value) {
        this.payAsBilledAccrueUndercharge = value;
    }

    private BigDecimal payAsBilledAccrueUnderchargePercent;

    /**
     * Getter for payAsBilledAccrueUnderchargePercent
     *
     * Pay Billed Accrue Percent
     */
    public BigDecimal getPayAsBilledAccrueUnderchargePercent() {
        return this.payAsBilledAccrueUnderchargePercent;
    }

    /**
     * Setter for payAsBilledAccrueUnderchargePercent
     *
     * Pay Billed Accrue Percent
     */
    public void setPayAsBilledAccrueUnderchargePercent(BigDecimal value) {
        this.payAsBilledAccrueUnderchargePercent = value;
    }

    private BigDecimal shortPayItemsAccrueUndercharge;

    /**
     * Getter for shortPayItemsAccrueUndercharge
     *
     * ShortPay Items UnderCharge
     */
    public BigDecimal getShortPayItemsAccrueUndercharge() {
        return this.shortPayItemsAccrueUndercharge;
    }

    /**
     * Setter for shortPayItemsAccrueUndercharge
     *
     * ShortPay Items UnderCharge
     */
    public void setShortPayItemsAccrueUndercharge(BigDecimal value) {
        this.shortPayItemsAccrueUndercharge = value;
    }

    private BigDecimal shortPayItemsAccrueUnderchargePercent;

    /**
     * Getter for shortPayItemsAccrueUnderchargePercent
     *
     * ShortPay Items UnderCharge Percent
     */
    public BigDecimal getShortPayItemsAccrueUnderchargePercent() {
        return this.shortPayItemsAccrueUnderchargePercent;
    }

    /**
     * Setter for shortPayItemsAccrueUnderchargePercent
     *
     * ShortPay Items UnderCharge Percent
     */
    public void setShortPayItemsAccrueUnderchargePercent(BigDecimal value) {
        this.shortPayItemsAccrueUnderchargePercent = value;
    }

    private BigDecimal markForReviewUndercharge;

    /**
     * Getter for markForReviewUndercharge
     *
     * Review UnderCharge
     */
    public BigDecimal getMarkForReviewUndercharge() {
        return this.markForReviewUndercharge;
    }

    /**
     * Setter for markForReviewUndercharge
     *
     * Review UnderCharge
     */
    public void setMarkForReviewUndercharge(BigDecimal value) {
        this.markForReviewUndercharge = value;
    }

    private BigDecimal markForReviewUnderchargePercent;

    /**
     * Getter for markForReviewUnderchargePercent
     *
     * Review UnderCharge Percent
     */
    public BigDecimal getMarkForReviewUnderchargePercent() {
        return this.markForReviewUnderchargePercent;
    }

    /**
     * Setter for markForReviewUnderchargePercent
     *
     * Review UnderCharge Percent
     */
    public void setMarkForReviewUnderchargePercent(BigDecimal value) {
        this.markForReviewUnderchargePercent = value;
    }

    private BigDecimal rejectUndercharge;

    /**
     * Getter for rejectUndercharge
     *
     * Reject UnderCharge
     */
    public BigDecimal getRejectUndercharge() {
        return this.rejectUndercharge;
    }

    /**
     * Setter for rejectUndercharge
     *
     * Reject UnderCharge
     */
    public void setRejectUndercharge(BigDecimal value) {
        this.rejectUndercharge = value;
    }

    private BigDecimal rejectUnderchargePercent;

    /**
     * Getter for rejectUnderchargePercent
     *
     * Reject UnderCharge Percent
     */
    public BigDecimal getRejectUnderchargePercent() {
        return this.rejectUnderchargePercent;
    }

    /**
     * Setter for rejectUnderchargePercent
     *
     * Reject UnderCharge Percent
     */
    public void setRejectUnderchargePercent(BigDecimal value) {
        this.rejectUnderchargePercent = value;
    }

    private BigDecimal payAsBilledOvercharge;

    /**
     * Getter for payAsBilledOvercharge
     *
     * Pay As BilledOvercharge
     */
    public BigDecimal getPayAsBilledOvercharge() {
        return this.payAsBilledOvercharge;
    }

    /**
     * Setter for payAsBilledOvercharge
     *
     * Pay As BilledOvercharge
     */
    public void setPayAsBilledOvercharge(BigDecimal value) {
        this.payAsBilledOvercharge = value;
    }

    private BigDecimal payAsBilledOverchargePercent;

    /**
     * Getter for payAsBilledOverchargePercent
     *
     * Pay As BilledOvercharge Percent
     */
    public BigDecimal getPayAsBilledOverchargePercent() {
        return this.payAsBilledOverchargePercent;
    }

    /**
     * Setter for payAsBilledOverchargePercent
     *
     * Pay As BilledOvercharge Percent
     */
    public void setPayAsBilledOverchargePercent(BigDecimal value) {
        this.payAsBilledOverchargePercent = value;
    }

    private BigDecimal shortPayAvalaraCalculated;

    /**
     * Getter for shortPayAvalaraCalculated
     *
     * Short Pay Avalara CalculatedTax
     */
    public BigDecimal getShortPayAvalaraCalculated() {
        return this.shortPayAvalaraCalculated;
    }

    /**
     * Setter for shortPayAvalaraCalculated
     *
     * Short Pay Avalara CalculatedTax
     */
    public void setShortPayAvalaraCalculated(BigDecimal value) {
        this.shortPayAvalaraCalculated = value;
    }

    private BigDecimal shortPayAvalaraCalculatedPercent;

    /**
     * Getter for shortPayAvalaraCalculatedPercent
     *
     * Short Pay Avalara CalculatedTax Percent
     */
    public BigDecimal getShortPayAvalaraCalculatedPercent() {
        return this.shortPayAvalaraCalculatedPercent;
    }

    /**
     * Setter for shortPayAvalaraCalculatedPercent
     *
     * Short Pay Avalara CalculatedTax Percent
     */
    public void setShortPayAvalaraCalculatedPercent(BigDecimal value) {
        this.shortPayAvalaraCalculatedPercent = value;
    }

    private BigDecimal shortPayItemsAccrueOvercharge;

    /**
     * Getter for shortPayItemsAccrueOvercharge
     *
     * Short Pay Items
     */
    public BigDecimal getShortPayItemsAccrueOvercharge() {
        return this.shortPayItemsAccrueOvercharge;
    }

    /**
     * Setter for shortPayItemsAccrueOvercharge
     *
     * Short Pay Items
     */
    public void setShortPayItemsAccrueOvercharge(BigDecimal value) {
        this.shortPayItemsAccrueOvercharge = value;
    }

    private BigDecimal shortPayItemsAccrueOverchargePercent;

    /**
     * Getter for shortPayItemsAccrueOverchargePercent
     *
     * Short Pay Items Percent
     */
    public BigDecimal getShortPayItemsAccrueOverchargePercent() {
        return this.shortPayItemsAccrueOverchargePercent;
    }

    /**
     * Setter for shortPayItemsAccrueOverchargePercent
     *
     * Short Pay Items Percent
     */
    public void setShortPayItemsAccrueOverchargePercent(BigDecimal value) {
        this.shortPayItemsAccrueOverchargePercent = value;
    }

    private BigDecimal markForReviewOvercharge;

    /**
     * Getter for markForReviewOvercharge
     *
     * Review OverCharge
     */
    public BigDecimal getMarkForReviewOvercharge() {
        return this.markForReviewOvercharge;
    }

    /**
     * Setter for markForReviewOvercharge
     *
     * Review OverCharge
     */
    public void setMarkForReviewOvercharge(BigDecimal value) {
        this.markForReviewOvercharge = value;
    }

    private BigDecimal markForReviewOverchargePercent;

    /**
     * Getter for markForReviewOverchargePercent
     *
     * Review OverCharge Percent
     */
    public BigDecimal getMarkForReviewOverchargePercent() {
        return this.markForReviewOverchargePercent;
    }

    /**
     * Setter for markForReviewOverchargePercent
     *
     * Review OverCharge Percent
     */
    public void setMarkForReviewOverchargePercent(BigDecimal value) {
        this.markForReviewOverchargePercent = value;
    }

    private BigDecimal rejectOvercharge;

    /**
     * Getter for rejectOvercharge
     *
     * Reject OverCharge
     */
    public BigDecimal getRejectOvercharge() {
        return this.rejectOvercharge;
    }

    /**
     * Setter for rejectOvercharge
     *
     * Reject OverCharge
     */
    public void setRejectOvercharge(BigDecimal value) {
        this.rejectOvercharge = value;
    }

    private BigDecimal rejectOverchargePercent;

    /**
     * Getter for rejectOverchargePercent
     *
     * Reject OverCharge Percent
     */
    public BigDecimal getRejectOverchargePercent() {
        return this.rejectOverchargePercent;
    }

    /**
     * Setter for rejectOverchargePercent
     *
     * Reject OverCharge Percent
     */
    public void setRejectOverchargePercent(BigDecimal value) {
        this.rejectOverchargePercent = value;
    }

    private Boolean isActive;

    /**
     * Getter for isActive
     *
     * Is Active
     */
    public Boolean getIsActive() {
        return this.isActive;
    }

    /**
     * Setter for isActive
     *
     * Is Active
     */
    public void setIsActive(Boolean value) {
        this.isActive = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * Country the rule applies to: an ISO 3166-1 alpha-2 code, or * for the default rule of countries without
    * their own rule (the default rule never applies to US, CA or IN). Defaults to US when not sent. CA is not allowed.
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * Country the rule applies to: an ISO 3166-1 alpha-2 code, or * for the default rule of countries without
    * their own rule (the default rule never applies to US, CA or IN). Defaults to US when not sent. CA is not allowed.
     */
    public void setCountry(String value) {
        this.country = value;
    }

    private String currencyCode;

    /**
     * Getter for currencyCode
     *
     * Currency of the amount thresholds (ISO 4217). Optional; a rule without a currency is treated as USD.
    * For every rule, US included, amount thresholds are converted to the document currency at the document date;
    * percentage thresholds are never converted.
     */
    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     * Setter for currencyCode
     *
     * Currency of the amount thresholds (ISO 4217). Optional; a rule without a currency is treated as USD.
    * For every rule, US included, amount thresholds are converted to the document currency at the document date;
    * percentage thresholds are never converted.
     */
    public void setCurrencyCode(String value) {
        this.currencyCode = value;
    }

    /**
     * Returns a JSON string representation of APConfigSettingSuccessResponseModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
