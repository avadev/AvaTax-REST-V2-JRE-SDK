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
 * A product exemption category groups the tax codes an exemption certificate can be limited to.
* A certificate limited to one or more categories is only exempt for transaction lines whose tax
* code belongs to one of those categories.
*  
* Categories are configured in the exemption certificate management portal and are identified by name.
* The full list can be obtained by calling the `ListCertificateProductExemptionCategories` API.
*  
* When creating or updating a certificate, only `name` is used; `taxCodes` is ignored.
 */
public class CertificateProductExemptionCategoryModel {


    private String name;

    /**
     * Getter for name
     *
     * The name of the product exemption category. Names are matched exactly.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Setter for name
     *
     * The name of the product exemption category. Names are matched exactly.
     */
    public void setName(String value) {
        this.name = value;
    }

    private ArrayList<CertificateProductExemptionTaxCodeModel> taxCodes;

    /**
     * Getter for taxCodes
     *
     * The tax codes covered by this product exemption category. Ignored when creating or updating a certificate.
     */
    public ArrayList<CertificateProductExemptionTaxCodeModel> getTaxCodes() {
        return this.taxCodes;
    }

    /**
     * Setter for taxCodes
     *
     * The tax codes covered by this product exemption category. Ignored when creating or updating a certificate.
     */
    public void setTaxCodes(ArrayList<CertificateProductExemptionTaxCodeModel> value) {
        this.taxCodes = value;
    }

    /**
     * Returns a JSON string representation of CertificateProductExemptionCategoryModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
