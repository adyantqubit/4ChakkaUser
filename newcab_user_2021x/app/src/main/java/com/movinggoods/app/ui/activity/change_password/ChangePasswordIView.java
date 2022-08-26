package com.movinggoods.app.ui.activity.change_password;

import com.movinggoods.app.base.MvpView;


public interface ChangePasswordIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);
}
