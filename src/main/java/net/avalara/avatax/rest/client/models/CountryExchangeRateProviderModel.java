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
 * The system-default exchange-rate provider assigned to a country.
 */
public class CountryExchangeRateProviderModel {


    private String providerCode;

    /**
     * Getter for providerCode
     *
     * The provider code, for example BOC or SNB.
     */
    public String getProviderCode() {
        return this.providerCode;
    }

    /**
     * Setter for providerCode
     *
     * The provider code, for example BOC or SNB.
     */
    public void setProviderCode(String value) {
        this.providerCode = value;
    }

    private String providerName;

    /**
     * Getter for providerName
     *
     * The provider display name.
     */
    public String getProviderName() {
        return this.providerName;
    }

    /**
     * Setter for providerName
     *
     * The provider display name.
     */
    public void setProviderName(String value) {
        this.providerName = value;
    }

    private String frequency;

    /**
     * Getter for frequency
     *
     * The assigned rate refresh frequency.
     */
    public String getFrequency() {
        return this.frequency;
    }

    /**
     * Setter for frequency
     *
     * The assigned rate refresh frequency.
     */
    public void setFrequency(String value) {
        this.frequency = value;
    }

    /**
     * Returns a JSON string representation of CountryExchangeRateProviderModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
