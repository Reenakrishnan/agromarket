
package com.agromarket;

import com.agromarket.entity.Farm;
import com.agromarket.entity.Perishable;
import java.time.LocalDate;

public class FarmTest {

    public static void main(String[] args) {

        Farm farm = new Farm(
                101, "Green Valley Farm", "Chennai", "Ravi"
        );

        Perishable tomato = new Perishable(
                1, 101, "Tomato", 50, 40,
                LocalDate.now(),
                LocalDate.now().plusDays(5)
        );

        farm.listProduce(tomato);

        System.out.println("Farm name: " + farm.getFarmName());
        System.out.println("Listed produce count: "
                + farm.getListedProduce().size());

        farm.delistProduce(1);

        System.out.println("Produce count after delisting: "
                + farm.getListedProduce().size());
    }
}
