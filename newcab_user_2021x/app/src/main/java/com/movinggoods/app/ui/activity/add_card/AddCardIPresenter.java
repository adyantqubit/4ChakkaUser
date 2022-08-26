package com.movinggoods.app.ui.activity.add_card;

import com.movinggoods.app.base.MvpPresenter;


interface AddCardIPresenter<V extends AddCardIView> extends MvpPresenter<V> {
    void card(String stripeToken);
}
