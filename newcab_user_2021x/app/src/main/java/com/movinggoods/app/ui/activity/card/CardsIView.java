package com.movinggoods.app.ui.activity.card;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Card;

import java.util.List;


public interface CardsIView extends MvpView {
    void onSuccess(List<Card> cardList);

    void onError(Throwable e);
}
