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
 * 
 */
public enum ThinkingMode {
    /** 
     * 
     */
    low(0),

    /** 
     * 
     */
    medium(1),

    /** 
     * 
     */
    high(2);

    private int value;
	private static HashMap map = new HashMap<>();
	
	private ThinkingMode(int value) {
		this.value = value;
	}
	
	static {
		for (ThinkingMode enumName : ThinkingMode.values()) {
			map.put(enumName.value, enumName);
		}
	}
	
	public static ThinkingMode valueOf(int intValue) {
		return (ThinkingMode) map.get(intValue);
	}
	
	public int getValue() {
		return value;
	}
}
