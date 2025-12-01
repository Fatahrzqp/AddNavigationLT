package com.example.addnavigationlunchtray.datasource

import com.example.addnavigationlunchtray.model.MenuItem.AccompanimentItem
import com.example.addnavigationlunchtray.model.MenuItem.EntreeItem
import com.example.addnavigationlunchtray.model.MenuItem.SideDishItem

/**
 * Map of available menu items to be displayed in the menu fragments.
 */
object DataSource {

    val entreeMenuItems = listOf(
        EntreeItem(
            name = "Nasi Pecel",
            description = "Nasi yang terdapat sayur dengan disiram saus kacang yang gurih",
            price = 15.000,
        ),
        EntreeItem(
            name = "Nasi Goreng",
            description = "Nasi yang digoreng dan dicampur dengan bumbu rahasia",
            price = 10.0000,
        ),
        EntreeItem(
            name = "Nasi Bebek",
            description = "Nasi dengan lauk bebek pilihan",
            price = 12.0000,
        ),
        EntreeItem(
            name = "Nasi Ayam",
            description = "Nasi dengan lauuk ayam",
            price = 5.0000,
        )
    )

    val sideDishMenuItems = listOf(
        SideDishItem(
            name = "Ati Ampela",
            description = "Menu tambahan" +
            "sambal",
            price = 5.00,
        ),
        SideDishItem(
            name = "Tahu",
            description = "Menuu Tambahan",
            price = 3.0000,
        ),
        SideDishItem(
            name = "Usus Goreng",
            description = "Menu Tambahan",
            price = 2.0000,
        ),
        SideDishItem(
            name = "Urap",
            description = "Menu Tambahan",
            price = 2.0000,
        )
    )

    val accompanimentMenuItems = listOf(
        AccompanimentItem(
            name = "Sambal Tomat",
            description = "Tambahan Sambal",
            price = 1.0000,
        ),
        AccompanimentItem(
            name = "Sambal Ijo",
            description = "Tambahan Sambal",
            price = 1.0000,
        ),
        AccompanimentItem(
            name = "Sambal Geprek",
            description = "Tambahan Sambal",
            price = 5.00,
        )
    )
}
