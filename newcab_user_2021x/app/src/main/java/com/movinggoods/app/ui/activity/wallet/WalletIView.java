package com.movinggoods.app.ui.activity.wallet;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AddWallet;
import com.movinggoods.app.data.network.model.WalletResponse;

public interface WalletIView extends MvpView {
    void onSuccess(AddWallet object);
    void onSuccess(WalletResponse response);

    void successs(AddWallet object);
    void onError(Throwable e);
}
