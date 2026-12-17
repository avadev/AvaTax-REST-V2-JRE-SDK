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
 * Represents a bulk update response model.
 */
public class ItemBulkUpdateOutputModel {


    private Integer total;

    /**
     * Getter for total
     *
     * Number of items in the request. Successes are `total` minus the number of `failed` rows; updated
    * items and items with nothing to change are both successes and are not listed.
     */
    public Integer getTotal() {
        return this.total;
    }

    /**
     * Setter for total
     *
     * Number of items in the request. Successes are `total` minus the number of `failed` rows; updated
    * items and items with nothing to change are both successes and are not listed.
     */
    public void setTotal(Integer value) {
        this.total = value;
    }

    private ArrayList<ItemBulkUpdateErrorModel> failed;

    /**
     * Getter for failed
     *
     * Only the items that failed, in request order. Empty when all succeeded. At most one row per item in the request.
     */
    public ArrayList<ItemBulkUpdateErrorModel> getFailed() {
        return this.failed;
    }

    /**
     * Setter for failed
     *
     * Only the items that failed, in request order. Empty when all succeeded. At most one row per item in the request.
     */
    public void setFailed(ArrayList<ItemBulkUpdateErrorModel> value) {
        this.failed = value;
    }

    /**
     * Returns a JSON string representation of ItemBulkUpdateOutputModel
     */
    @Override
    public String toString() {
        return JsonSerializer.SerializeObject(this);
    }
}
