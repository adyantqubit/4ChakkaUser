package com.movinggoods.app.ui.activity.wallet;

import com.google.gson.JsonObject;
import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AddWallet;
import com.movinggoods.app.data.network.model.WalletResponse;

public interface WalletIView extends MvpView {
    void onSuccess(AddWallet object);
    void onSuccess(WalletResponse response);
    void successs(AddWallet object);
    void onError(Throwable e);
    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */
    void onCreateCashfreeOrderSuccess(JsonObject obj);

    /**
     * End of code addition
     */
}
