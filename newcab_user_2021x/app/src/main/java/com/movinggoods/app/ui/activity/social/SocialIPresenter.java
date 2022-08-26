package com.movinggoods.app.ui.activity.social;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;

public interface SocialIPresenter<V extends SocialIView> extends MvpPresenter<V> {
    void socialsignup(HashMap<String, Object> obj);

    void loginFacebook(HashMap<String, Object> obj);
}
