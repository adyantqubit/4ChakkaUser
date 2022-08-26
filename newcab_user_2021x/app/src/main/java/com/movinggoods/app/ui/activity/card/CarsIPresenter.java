package com.movinggoods.app.ui.activity.card;

import com.movinggoods.app.base.MvpPresenter;


public interface CarsIPresenter<V extends CardsIView> extends MvpPresenter<V> {
    void card();
}
