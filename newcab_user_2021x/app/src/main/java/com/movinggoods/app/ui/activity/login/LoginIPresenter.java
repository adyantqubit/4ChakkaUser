package com.movinggoods.app.ui.activity.login;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface LoginIPresenter<V extends LoginIView> extends MvpPresenter<V> {
    void login(HashMap<String, Object> obj);

    void forgotPassword(String email);
    void forgotPassword1(String mobile);
}
