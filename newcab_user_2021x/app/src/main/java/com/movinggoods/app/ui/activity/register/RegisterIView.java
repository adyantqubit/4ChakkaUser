package com.movinggoods.app.ui.activity.register;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.PhoneOtpResponse;
import com.movinggoods.app.data.network.model.RegisterResponse;
import com.movinggoods.app.data.network.model.SettingsResponse;

public interface RegisterIView extends MvpView {

    void onSuccess(SettingsResponse response);

    void onSuccess(RegisterResponse object);

    void onOtpSuccess(PhoneOtpResponse object);

    void onSuccess(Object object);

    void onSuccessPhoneNumber(Object object);

    void onVerifyPhoneNumberError(Throwable e);


    void onError(Throwable e);

    void onVerifyEmailError(Throwable e);

}
