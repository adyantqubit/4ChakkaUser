package com.movinggoods.app.ui.activity.payment;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Card;

import java.util.List;

public interface PaymentIView extends MvpView {

    void onSuccess(Object card);

    void onSuccess(List<Card> cards);

    void onAddCardSuccess(Object cards);

    void onError(Throwable e);


}
