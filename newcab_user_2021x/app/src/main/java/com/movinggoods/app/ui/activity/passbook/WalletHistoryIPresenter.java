package com.movinggoods.app.ui.activity.passbook;

import com.movinggoods.app.base.MvpPresenter;

public interface WalletHistoryIPresenter<V extends WalletHistoryIView> extends MvpPresenter<V> {
    void wallet();
}
