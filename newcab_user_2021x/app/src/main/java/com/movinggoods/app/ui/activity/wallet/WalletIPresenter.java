package com.movinggoods.app.ui.activity.wallet;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;

public interface WalletIPresenter<V extends WalletIView> extends MvpPresenter<V> {
    void addMoney(HashMap<String, Object> obj);
    void wallet();


}
