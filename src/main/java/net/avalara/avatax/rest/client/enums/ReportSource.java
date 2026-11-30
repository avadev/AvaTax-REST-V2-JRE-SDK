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
 * Defines report source.
 */
public enum ReportSource {
    /** 
     * snowflake
     */
    SNOWFLAKE(0),

    /** 
     * mongodb
     */
    MONGODB(1),

    /** 
     * returns api
     */
    RETURNSAPI(2),

    /** 
     * tax region and tax type
     */
    TAXREGION(3),

    /** 
     * accounts payable document
     */
    APDOCUMENT(4),

    /** 
     * accounts payable document line detail
     */
    APDOCUMENTLINEDETAIL(5),

    /** 
     * document line detail all taxes
     */
    DOCUMENTLINEDETAILALLTAXES(6),

    /** 
     * document summary
     */
    DOCUMENTSUMMARY(7),

    /** 
     * document
     */
    DOCUMENT(8),

    /** 
     * committed document lines exported to the SVR (VAT) platform
     */
    SVREXPORT(9);

    private int value;
	private static HashMap map = new HashMap<>();
	
	private ReportSource(int value) {
		this.value = value;
	}
	
	static {
		for (ReportSource enumName : ReportSource.values()) {
			map.put(enumName.value, enumName);
		}
	}
	
	public static ReportSource valueOf(int intValue) {
		return (ReportSource) map.get(intValue);
	}
	
	public int getValue() {
		return value;
	}
}
