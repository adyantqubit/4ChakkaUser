package com.movinggoods.app.ui.activity.payment;

import com.movinggoods.app.base.MvpPresenter;


public interface PaymentIPresenter<V extends PaymentIView> extends MvpPresenter<V> {
    void deleteCard(String cardId);
    void card();

    void addCard(String cardId);

}
