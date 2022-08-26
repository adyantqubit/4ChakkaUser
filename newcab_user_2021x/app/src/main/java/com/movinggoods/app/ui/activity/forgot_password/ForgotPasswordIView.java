package com.movinggoods.app.ui.activity.forgot_password;

import com.movinggoods.app.base.MvpView;


public interface ForgotPasswordIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);
}
