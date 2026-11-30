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
 * A tax code covered by a product exemption category. Read-only: ignored when sent on certificate create / update.
 */
public class CertificateProductExemptionTaxCodeModel {


    private Integer id;

    /**
     * Getter for id
     *
     * A unique ID number representing this tax code within the product exemption category.
     */
    public Integer getId() {
        return this.id;
    }

    /**
     * Setter for id
     *
     * A unique ID number representing this tax code within the product exemption category.
     */
    public void setId(Integer value) {
        this.id = value;
    }

    private String taxCode;

    /**
     * Getter for taxCode
     *
     * The tax code.
     */
    public String getTaxCode() {
        return this.taxCode;
    }

    /**
     * Setter for taxCode
     *
     * The tax code.
     */
    public void setTaxCode(String value) {
        this.taxCode = value;
    }

    /**
     * Returns a JSON string representation of CertificateProductExemptionTaxCodeModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
