package com.movinggoods.app.ui.activity.wallet;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AddWallet;

public interface WalletIView extends MvpView {
    void onSuccess(AddWallet object);

    void successs(AddWallet object);
    void onError(Throwable e);
}
