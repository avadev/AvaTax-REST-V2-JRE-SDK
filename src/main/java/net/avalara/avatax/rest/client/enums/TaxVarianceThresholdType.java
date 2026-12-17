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
 * AP tax variance threshold evaluation type.
 */
public enum TaxVarianceThresholdType {
    /** 
     * Evaluate tax variance using amount thresholds only.
     */
    Amount(0),

    /** 
     * Evaluate tax variance using percentage thresholds only.
     */
    Percentage(1),

    /** 
     * Evaluate tax variance using both the amount and the percentage thresholds.
     */
    AmountAndPercentage(2),

    /** 
     * Evaluate tax variance using either the amount or the percentage threshold.
     */
    AmountOrPercentage(3);

    private int value;
	private static HashMap map = new HashMap<>();
	
	private TaxVarianceThresholdType(int value) {
		this.value = value;
	}
	
	static {
		for (TaxVarianceThresholdType enumName : TaxVarianceThresholdType.values()) {
			map.put(enumName.value, enumName);
		}
	}
	
	public static TaxVarianceThresholdType valueOf(int intValue) {
		return (TaxVarianceThresholdType) map.get(intValue);
	}
	
	public int getValue() {
		return value;
	}
}
