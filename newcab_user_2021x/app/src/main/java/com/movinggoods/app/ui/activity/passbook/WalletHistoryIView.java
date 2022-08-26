package com.movinggoods.app.ui.activity.passbook;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.WalletResponse;

public interface WalletHistoryIView extends MvpView {
    void onSuccess(WalletResponse response);

    void onError(Throwable e);
}
