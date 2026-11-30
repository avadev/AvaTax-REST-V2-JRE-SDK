package net.avalara.avatax.rest.client.enums;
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
 * Indicates which tax figure was chosen as authoritative during tax
 *  reconciliation (comparing the tax the customer collected against the tax
 *  AvaTax recalculated). Numeric values must match the seed rows of the
 *  dbo.TaxBasis lookup table in the AvaTaxAccount database.
 */
public enum TaxBasis {
    /** 
     * The collected tax was used as the final tax to remit.
     */
    Collected(0),

    /** 
     * The AvaTax-recalculated tax was used as the final tax to remit.
     */
    Recalculated(1),

    /** 
     * Collected and recalculated tax matched; no variance.
     */
    NoVariance(2);

    private int value;
	private static HashMap map = new HashMap<>();
	
	private TaxBasis(int value) {
		this.value = value;
	}
	
	static {
		for (TaxBasis enumName : TaxBasis.values()) {
			map.put(enumName.value, enumName);
		}
	}
	
	public static TaxBasis valueOf(int intValue) {
		return (TaxBasis) map.get(intValue);
	}
	
	public int getValue() {
		return value;
	}
}
