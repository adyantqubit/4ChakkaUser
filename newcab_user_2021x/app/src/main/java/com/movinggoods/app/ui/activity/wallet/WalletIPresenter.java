package com.movinggoods.app.ui.activity.wallet;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;

public interface WalletIPresenter<V extends WalletIView> extends MvpPresenter<V> {
    void addMoney(HashMap<String, Object> obj);
    void wallet();

    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */
    void createCashfreeOrder(String amount);
    void addMoneyCashfree(String amount);
    /**
     * End of code addition
     */
}
