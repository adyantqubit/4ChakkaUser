package com.movinggoods.app.ui.activity.forgot_password;


import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface ForgotPasswordIPresenter<V extends ForgotPasswordIView> extends MvpPresenter<V> {
    void resetPassword(HashMap<String, Object> parms);
}
