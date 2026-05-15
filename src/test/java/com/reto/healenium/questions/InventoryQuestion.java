package com.reto.healenium.questions;

import com.reto.healenium.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class InventoryQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.INVENTORY_TITLE.resolveFor(actor).isVisible();
    }

    public static InventoryQuestion inventoryIsVisible() {
        return new InventoryQuestion();
    }
}
