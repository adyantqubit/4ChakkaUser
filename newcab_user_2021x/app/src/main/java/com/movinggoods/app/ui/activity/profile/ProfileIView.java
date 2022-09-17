package com.movinggoods.app.ui.activity.profile;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.User;

public interface ProfileIView extends MvpView {

    void onSuccess(User user);

    void onUpdateSuccess(User user);

    void onError(Throwable e);

    void onSuccessPhoneNumber(Object object);

    void onVerifyPhoneNumberError(Throwable e);

    void onSuccessLogout(Object object);
}
