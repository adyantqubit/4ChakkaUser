package com.movinggoods.app.ui.activity.account;
/**
 * Created by Ashish on 02-10-2022
 * Issue No - Chakka-129
 * Reason - Payment gateway integration
 */
import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AccountResponse;

public interface AccountIView extends MvpView {
    void onAddAccountSuccess(AccountResponse account);
    void onSuccess(Object object);

    void onError(Object e);


    void onWithdrawSuccess(Object msg);
}
