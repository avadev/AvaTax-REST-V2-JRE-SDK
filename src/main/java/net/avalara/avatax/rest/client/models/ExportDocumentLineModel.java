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
 * An input model for executing a report detailed to the document line level
 */
public class ExportDocumentLineModel {


    private ReportFormat format;

    /**
     * Getter for format
     *
     * The file format.
     */
    public ReportFormat getFormat() {
        return this.format;
    }

    /**
     * Setter for format
     *
     * The file format.
     */
    public void setFormat(ReportFormat value) {
        this.format = value;
    }

    private Date startDate;

    /**
     * Getter for startDate
     *
     * The start date filter for report execution. If no date provided, same date of last month will be used as the startDate.
    * Accepts date in short format yyyy-mm-dd as well as date time stamp
     */
    public Date getStartDate() {
        return this.startDate;
    }

    /**
     * Setter for startDate
     *
     * The start date filter for report execution. If no date provided, same date of last month will be used as the startDate.
    * Accepts date in short format yyyy-mm-dd as well as date time stamp
     */
    public void setStartDate(Date value) {
        this.startDate = value;
    }

    private Date endDate;

    /**
     * Getter for endDate
     *
     * The end date filter for report execution. If no date provided, today's date will be used as the endDate.
    * Accepts date in short format yyyy-mm-dd as well as date time stamp
     */
    public Date getEndDate() {
        return this.endDate;
    }

    /**
     * Setter for endDate
     *
     * The end date filter for report execution. If no date provided, today's date will be used as the endDate.
    * Accepts date in short format yyyy-mm-dd as well as date time stamp
     */
    public void setEndDate(Date value) {
        this.endDate = value;
    }

    private String country;

    /**
     * Getter for country
     *
     * The transactions in the country you wish to run a report.
    * Use "ALL" for all countries
    * Use "ALL Non-US" for all international countries
    * Or use a single 2-char ISO country code
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Setter for country
     *
     * The transactions in the country you wish to run a report.
    * Use "ALL" for all countries
    * Use "ALL Non-US" for all international countries
    * Or use a single 2-char ISO country code
     */
    public void setCountry(String value) {
        this.country = value;
    }

    private String state;

    /**
     * Getter for state
     *
     * The state associated with the transactions you wish to run a report.
    * Use "ALL" for all states or 2-char state code.
     */
    public String getState() {
        return this.state;
    }

    /**
     * Setter for state
     *
     * The state associated with the transactions you wish to run a report.
    * Use "ALL" for all states or 2-char state code.
     */
    public void setState(String value) {
        this.state = value;
    }

    private ReportDateFilter dateFilter;

    /**
     * Getter for dateFilter
     *
     * The type of date to filter your transactions
     */
    public ReportDateFilter getDateFilter() {
        return this.dateFilter;
    }

    /**
     * Setter for dateFilter
     *
     * The type of date to filter your transactions
     */
    public void setDateFilter(ReportDateFilter value) {
        this.dateFilter = value;
    }

    private ReportDocType docType;

    /**
     * Getter for docType
     *
     * The transaction type you want to run a report on
     */
    public ReportDocType getDocType() {
        return this.docType;
    }

    /**
     * Setter for docType
     *
     * The transaction type you want to run a report on
     */
    public void setDocType(ReportDocType value) {
        this.docType = value;
    }

    private String currencyCode;

    /**
     * Getter for currencyCode
     *
     * The currency your report is displayed in.
    * Accepts "USD" or leave this blank to get all the documents with all the currencies
     */
    public String getCurrencyCode() {
        return this.currencyCode;
    }

    /**
     * Setter for currencyCode
     *
     * The currency your report is displayed in.
    * Accepts "USD" or leave this blank to get all the documents with all the currencies
     */
    public void setCurrencyCode(String value) {
        this.currencyCode = value;
    }

    private Integer numberOfPartitions;

    /**
     * Getter for numberOfPartitions
     *
     * DEPRECATED - Date: 02/18/2026, Version: 26.3.0, Message: This field is deprecated. Please do not use it. This will be removed from the model on 08/18/2027.
    * Number of partitions (2 - 250) to split the report into.
    * If a value is provided for this property, a value must also be provided for the partition property.
     */
    public Integer getNumberOfPartitions() {
        return this.numberOfPartitions;
    }

    /**
     * Setter for numberOfPartitions
     *
     * DEPRECATED - Date: 02/18/2026, Version: 26.3.0, Message: This field is deprecated. Please do not use it. This will be removed from the model on 08/18/2027.
    * Number of partitions (2 - 250) to split the report into.
    * If a value is provided for this property, a value must also be provided for the partition property.
     */
    public void setNumberOfPartitions(Integer value) {
        this.numberOfPartitions = value;
    }

    private Integer partition;

    /**
     * Getter for partition
     *
     * DEPRECATED - Date: 02/18/2026, Version: 26.3.0, Message: This field is deprecated. Please do not use it. This will be removed from the model on 08/18/2027.
    * The zero-based partition number to retrieve in this export request.
    * If a value is provided for this property, a value must also be provided for the numberOfPartitions property.
     */
    public Integer getPartition() {
        return this.partition;
    }

    /**
     * Setter for partition
     *
     * DEPRECATED - Date: 02/18/2026, Version: 26.3.0, Message: This field is deprecated. Please do not use it. This will be removed from the model on 08/18/2027.
    * The zero-based partition number to retrieve in this export request.
    * If a value is provided for this property, a value must also be provided for the numberOfPartitions property.
     */
    public void setPartition(Integer value) {
        this.partition = value;
    }

    private Boolean isLocked;

    /**
     * Getter for isLocked
     *
     * If true, include only documents that are locked.
    * If false, include only documents that are not locked.
    * Defaults to false if not specified.
     */
    public Boolean getIsLocked() {
        return this.isLocked;
    }

    /**
     * Setter for isLocked
     *
     * If true, include only documents that are locked.
    * If false, include only documents that are not locked.
    * Defaults to false if not specified.
     */
    public void setIsLocked(Boolean value) {
        this.isLocked = value;
    }

    private String merchantSellerIdentifier;

    /**
     * Getter for merchantSellerIdentifier
     *
     * If set, include only documents associated with these merchantSellerIds.Multiple merchantSellerIds should be sent by comma separated values.
     */
    public String getMerchantSellerIdentifier() {
        return this.merchantSellerIdentifier;
    }

    /**
     * Setter for merchantSellerIdentifier
     *
     * If set, include only documents associated with these merchantSellerIds.Multiple merchantSellerIds should be sent by comma separated values.
     */
    public void setMerchantSellerIdentifier(String value) {
        this.merchantSellerIdentifier = value;
    }

    private DocumentStatus documentStatus;

    /**
     * Getter for documentStatus
     *
     * DocumentStatus
    * For documentStatus, accepted values are: Saved, Posted, Committed, Cancelled, Uncommitted, All.
    * Use All to include documents of every supported status.
     */
    public DocumentStatus getDocumentStatus() {
        return this.documentStatus;
    }

    /**
     * Setter for documentStatus
     *
     * DocumentStatus
    * For documentStatus, accepted values are: Saved, Posted, Committed, Cancelled, Uncommitted, All.
    * Use All to include documents of every supported status.
     */
    public void setDocumentStatus(DocumentStatus value) {
        this.documentStatus = value;
    }

    private Boolean isModifiedDateSameAsDocumentDate;

    /**
     * Getter for isModifiedDateSameAsDocumentDate
     *
     * Use this parameter when dateFilter = ModifiedDate.
    * For dateFilter = DocumentDate, PaymentDate, TaxDate or ReportingDate, the isModifiedDateSameAsDocumentDate parameter is ignored.
    * Set this parameter to true when you would like to get Documents which have the Document Date same as Modified Date.
    * Defaults to false if not specified.
     */
    public Boolean getIsModifiedDateSameAsDocumentDate() {
        return this.isModifiedDateSameAsDocumentDate;
    }

    /**
     * Setter for isModifiedDateSameAsDocumentDate
     *
     * Use this parameter when dateFilter = ModifiedDate.
    * For dateFilter = DocumentDate, PaymentDate, TaxDate or ReportingDate, the isModifiedDateSameAsDocumentDate parameter is ignored.
    * Set this parameter to true when you would like to get Documents which have the Document Date same as Modified Date.
    * Defaults to false if not specified.
     */
    public void setIsModifiedDateSameAsDocumentDate(Boolean value) {
        this.isModifiedDateSameAsDocumentDate = value;
    }

    private String taxGroup;

    /**
     * Getter for taxGroup
     *
     * TaxGroup is required to support Sales tax (Sales + SellersUse) and VAT (Input+ Output).
    * TaxTypes, such as Lodging, Bottle, LandedCost, Ewaste, BevAlc, etc
     */
    public String getTaxGroup() {
        return this.taxGroup;
    }

    /**
     * Setter for taxGroup
     *
     * TaxGroup is required to support Sales tax (Sales + SellersUse) and VAT (Input+ Output).
    * TaxTypes, such as Lodging, Bottle, LandedCost, Ewaste, BevAlc, etc
     */
    public void setTaxGroup(String value) {
        this.taxGroup = value;
    }

    private String taxName;

    /**
     * Getter for taxName
     *
     * The description of the tax
     */
    public String getTaxName() {
        return this.taxName;
    }

    /**
     * Setter for taxName
     *
     * The description of the tax
     */
    public void setTaxName(String value) {
        this.taxName = value;
    }

    private String taxCode;

    /**
     * Getter for taxCode
     *
     * The AvaTax tax code or customer tax code associated with the item or SKU in the transaction
     */
    public String getTaxCode() {
        return this.taxCode;
    }

    /**
     * Setter for taxCode
     *
     * The AvaTax tax code or customer tax code associated with the item or SKU in the transaction
     */
    public void setTaxCode(String value) {
        this.taxCode = value;
    }

    private String customerVendorCode;

    /**
     * Getter for customerVendorCode
     *
     * The code your business application uses to identify a customer or vendor
     */
    public String getCustomerVendorCode() {
        return this.customerVendorCode;
    }

    /**
     * Setter for customerVendorCode
     *
     * The code your business application uses to identify a customer or vendor
     */
    public void setCustomerVendorCode(String value) {
        this.customerVendorCode = value;
    }

    private String taxSubType;

    /**
     * Getter for taxSubType
     *
     * Defines the individual taxes associated with a TaxType category, such as Lodging TaxType which supports numerous TaxSubTypes, including Hotel, Occupancy, ConventionCenter, Accommotations, etc.
     */
    public String getTaxSubType() {
        return this.taxSubType;
    }

    /**
     * Setter for taxSubType
     *
     * Defines the individual taxes associated with a TaxType category, such as Lodging TaxType which supports numerous TaxSubTypes, including Hotel, Occupancy, ConventionCenter, Accommotations, etc.
     */
    public void setTaxSubType(String value) {
        this.taxSubType = value;
    }

    private ReportSource reportSource;

    /**
     * Getter for reportSource
     *
     * Defines report source.
     */
    public ReportSource getReportSource() {
        return this.reportSource;
    }

    /**
     * Setter for reportSource
     *
     * Defines report source.
     */
    public void setReportSource(ReportSource value) {
        this.reportSource = value;
    }

    private LiabilityParametersModel liabilityParameters;

    /**
     * Getter for liabilityParameters
     *
     * 
     */
    public LiabilityParametersModel getLiabilityParameters() {
        return this.liabilityParameters;
    }

    /**
     * Setter for liabilityParameters
     *
     * 
     */
    public void setLiabilityParameters(LiabilityParametersModel value) {
        this.liabilityParameters = value;
    }

    private Compression compression;

    /**
     * Getter for compression
     *
     * Defines the compression mode of the result file
    * For compression, the accepted values are: NONE, GZIP
     */
    public Compression getCompression() {
        return this.compression;
    }

    /**
     * Setter for compression
     *
     * Defines the compression mode of the result file
    * For compression, the accepted values are: NONE, GZIP
     */
    public void setCompression(Compression value) {
        this.compression = value;
    }

    private Boolean includeDocumentLineDetails;

    /**
     * Getter for includeDocumentLineDetails
     *
     * If true, include document line details in the generated report.
    * If false, include only document line in the generated report.
    * Defaults to false if not specified.
     */
    public Boolean getIncludeDocumentLineDetails() {
        return this.includeDocumentLineDetails;
    }

    /**
     * Setter for includeDocumentLineDetails
     *
     * If true, include document line details in the generated report.
    * If false, include only document line in the generated report.
    * Defaults to false if not specified.
     */
    public void setIncludeDocumentLineDetails(Boolean value) {
        this.includeDocumentLineDetails = value;
    }

    private Boolean includeMultiTaxLineDetails;

    /**
     * Getter for includeMultiTaxLineDetails
     *
     * If true, include multi tax line details in the generated report.
    * If false, include document or document line in the generated report based on includeDocumentLineDetails.
    * Defaults to false if not specified.
     */
    public Boolean getIncludeMultiTaxLineDetails() {
        return this.includeMultiTaxLineDetails;
    }

    /**
     * Setter for includeMultiTaxLineDetails
     *
     * If true, include multi tax line details in the generated report.
    * If false, include document or document line in the generated report based on includeDocumentLineDetails.
    * Defaults to false if not specified.
     */
    public void setIncludeMultiTaxLineDetails(Boolean value) {
        this.includeMultiTaxLineDetails = value;
    }

    private Boolean incorrectCurrencyOnly;

    /**
     * Getter for incorrectCurrencyOnly
     *
     * If true, shows all transactions that are in the incorrect currency.
    * If false, hides all transactions that are in the incorrect currency.
    * Defaults to false if not specified.
     */
    public Boolean getIncorrectCurrencyOnly() {
        return this.incorrectCurrencyOnly;
    }

    /**
     * Setter for incorrectCurrencyOnly
     *
     * If true, shows all transactions that are in the incorrect currency.
    * If false, hides all transactions that are in the incorrect currency.
    * Defaults to false if not specified.
     */
    public void setIncorrectCurrencyOnly(Boolean value) {
        this.incorrectCurrencyOnly = value;
    }

    private Boolean includeAdditionalAttributes;

    /**
     * Getter for includeAdditionalAttributes
     *
     * If true, shows all additional transaction attributes.
    * If false, hides all additional transaction attributes.
    * Defaults to false if not specified.
     */
    public Boolean getIncludeAdditionalAttributes() {
        return this.includeAdditionalAttributes;
    }

    /**
     * Setter for includeAdditionalAttributes
     *
     * If true, shows all additional transaction attributes.
    * If false, hides all additional transaction attributes.
    * Defaults to false if not specified.
     */
    public void setIncludeAdditionalAttributes(Boolean value) {
        this.includeAdditionalAttributes = value;
    }

    private Boolean includeUserDefinedFields;

    /**
     * Getter for includeUserDefinedFields
     *
     * If true, shows all user defined fields.
    * If false, hides all user defined fields.
    * Defaults to false if not specified.
     */
    public Boolean getIncludeUserDefinedFields() {
        return this.includeUserDefinedFields;
    }

    /**
     * Setter for includeUserDefinedFields
     *
     * If true, shows all user defined fields.
    * If false, hides all user defined fields.
    * Defaults to false if not specified.
     */
    public void setIncludeUserDefinedFields(Boolean value) {
        this.includeUserDefinedFields = value;
    }

    private Boolean isDocUdfFlag;

    /**
     * Getter for isDocUdfFlag
     *
     * If true, shows document level user defined fields.
    * If false, hides document level user defined fields.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public Boolean getIsDocUdfFlag() {
        return this.isDocUdfFlag;
    }

    /**
     * Setter for isDocUdfFlag
     *
     * If true, shows document level user defined fields.
    * If false, hides document level user defined fields.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public void setIsDocUdfFlag(Boolean value) {
        this.isDocUdfFlag = value;
    }

    private Boolean isDLUdfFlag;

    /**
     * Getter for isDLUdfFlag
     *
     * If true, shows document line level user defined fields.
    * If false, hides document line level user defined fields.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public Boolean getIsDLUdfFlag() {
        return this.isDLUdfFlag;
    }

    /**
     * Setter for isDLUdfFlag
     *
     * If true, shows document line level user defined fields.
    * If false, hides document line level user defined fields.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public void setIsDLUdfFlag(Boolean value) {
        this.isDLUdfFlag = value;
    }

    private Boolean isLineLevelTaxbreakdown;

    /**
     * Getter for isLineLevelTaxbreakdown
     *
     * If true, shows line level tax breakdown.
    * If false, hides line level tax breakdown.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public Boolean getIsLineLevelTaxbreakdown() {
        return this.isLineLevelTaxbreakdown;
    }

    /**
     * Setter for isLineLevelTaxbreakdown
     *
     * If true, shows line level tax breakdown.
    * If false, hides line level tax breakdown.
    * Only honored for DocumentLineDetailAllTaxes and DocumentLineDetail reports.
    * Defaults to false if not specified.
     */
    public void setIsLineLevelTaxbreakdown(Boolean value) {
        this.isLineLevelTaxbreakdown = value;
    }

    private Boolean isDocParameterBag;

    /**
     * Getter for isDocParameterBag
     *
     * If true, shows document level parameter bag fields.
    * If false, hides document level parameter bag fields.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public Boolean getIsDocParameterBag() {
        return this.isDocParameterBag;
    }

    /**
     * Setter for isDocParameterBag
     *
     * If true, shows document level parameter bag fields.
    * If false, hides document level parameter bag fields.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public void setIsDocParameterBag(Boolean value) {
        this.isDocParameterBag = value;
    }

    private Boolean isDLParameterBag;

    /**
     * Getter for isDLParameterBag
     *
     * If true, shows document line level parameter bag fields.
    * If false, hides document line level parameter bag fields.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public Boolean getIsDLParameterBag() {
        return this.isDLParameterBag;
    }

    /**
     * Setter for isDLParameterBag
     *
     * If true, shows document line level parameter bag fields.
    * If false, hides document line level parameter bag fields.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public void setIsDLParameterBag(Boolean value) {
        this.isDLParameterBag = value;
    }

    private Boolean excludeExpandedDataFields;

    /**
     * Getter for excludeExpandedDataFields
     *
     * If true, excludes expanded data fields from the report.
    * If false, includes expanded data fields in the report.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public Boolean getExcludeExpandedDataFields() {
        return this.excludeExpandedDataFields;
    }

    /**
     * Setter for excludeExpandedDataFields
     *
     * If true, excludes expanded data fields from the report.
    * If false, includes expanded data fields in the report.
    * Only honored for DocumentLineDetailAllTaxes reports.
    * Defaults to false if not specified.
     */
    public void setExcludeExpandedDataFields(Boolean value) {
        this.excludeExpandedDataFields = value;
    }

    private String importId;

    /**
     * Getter for importId
     *
     * Sets the ImportId for Accounts Payable reports.
    * Defaults to an empty string if not specified.
     */
    public String getImportId() {
        return this.importId;
    }

    /**
     * Setter for importId
     *
     * Sets the ImportId for Accounts Payable reports.
    * Defaults to an empty string if not specified.
     */
    public void setImportId(String value) {
        this.importId = value;
    }

    private Boolean filterAtLineLevel;

    /**
     * Getter for filterAtLineLevel
     *
     * If true, filter using the user-defined field at the document line level.
    * If false, filter using the user-defined field at the document level.
    * Defaults to true if not specified.
     */
    public Boolean getFilterAtLineLevel() {
        return this.filterAtLineLevel;
    }

    /**
     * Setter for filterAtLineLevel
     *
     * If true, filter using the user-defined field at the document line level.
    * If false, filter using the user-defined field at the document level.
    * Defaults to true if not specified.
     */
    public void setFilterAtLineLevel(Boolean value) {
        this.filterAtLineLevel = value;
    }

    private HashMap<String, String> udfFilter;

    /**
     * Getter for udfFilter
     *
     * Sets a user-defined field filter as a name/value pair.
    * Only one name/value pair is allowed.
    * Returns null if both name and value are not set.
     */
    public HashMap<String, String> getUdfFilter() {
        return this.udfFilter;
    }

    /**
     * Setter for udfFilter
     *
     * Sets a user-defined field filter as a name/value pair.
    * Only one name/value pair is allowed.
    * Returns null if both name and value are not set.
     */
    public void setUdfFilter(HashMap<String, String> value) {
        this.udfFilter = value;
    }

    private ArrayList<String> jurisdictionNames;

    /**
     * Getter for jurisdictionNames
     *
     * The names of the jurisdictions for which document lines are fetched.
    * Defaults to null if not specified.
     */
    public ArrayList<String> getJurisdictionNames() {
        return this.jurisdictionNames;
    }

    /**
     * Setter for jurisdictionNames
     *
     * The names of the jurisdictions for which document lines are fetched.
    * Defaults to null if not specified.
     */
    public void setJurisdictionNames(ArrayList<String> value) {
        this.jurisdictionNames = value;
    }

    private Boolean includePOAandPOO;

    /**
     * Getter for includePOAandPOO
     *
     * If true, include Point of Order Acceptance (POA) and Point of Order Origin (POO) in the generated report.
    * If false, exclude POA and POO from the generated report.
    * Defaults to false if not specified.
     */
    public Boolean getIncludePOAandPOO() {
        return this.includePOAandPOO;
    }

    /**
     * Setter for includePOAandPOO
     *
     * If true, include Point of Order Acceptance (POA) and Point of Order Origin (POO) in the generated report.
    * If false, exclude POA and POO from the generated report.
    * Defaults to false if not specified.
     */
    public void setIncludePOAandPOO(Boolean value) {
        this.includePOAandPOO = value;
    }

    private ArrayList<Integer> companyIds;

    /**
     * Getter for companyIds
     *
     * List of company IDs to include in the report.
    * Only supported for the Document Line and Document Line Detail reports
    * (reportSource = SNOWFLAKE with includeMultiTaxLineDetails = false) and the
    * Document Line Detail All Taxes report (reportSource = DOCUMENTLINEDETAILALLTAXES)
    * and the SVR export (reportSource = SVREXPORT).
    * If not specified, only the current company is included.
     */
    public ArrayList<Integer> getCompanyIds() {
        return this.companyIds;
    }

    /**
     * Setter for companyIds
     *
     * List of company IDs to include in the report.
    * Only supported for the Document Line and Document Line Detail reports
    * (reportSource = SNOWFLAKE with includeMultiTaxLineDetails = false) and the
    * Document Line Detail All Taxes report (reportSource = DOCUMENTLINEDETAILALLTAXES)
    * and the SVR export (reportSource = SVREXPORT).
    * If not specified, only the current company is included.
     */
    public void setCompanyIds(ArrayList<Integer> value) {
        this.companyIds = value;
    }

    private Boolean isOverwrite;

    /**
     * Getter for isOverwrite
     *
     * Only supported for the SVR export (reportSource = SVREXPORT).
    * If true, re-exports the requested window even if it was already exported.
    * If false, a window that was already exported is skipped.
    * Defaults to false if not specified.
     */
    public Boolean getIsOverwrite() {
        return this.isOverwrite;
    }

    /**
     * Setter for isOverwrite
     *
     * Only supported for the SVR export (reportSource = SVREXPORT).
    * If true, re-exports the requested window even if it was already exported.
    * If false, a window that was already exported is skipped.
    * Defaults to false if not specified.
     */
    public void setIsOverwrite(Boolean value) {
        this.isOverwrite = value;
    }

    /**
     * Returns a JSON string representation of ExportDocumentLineModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
