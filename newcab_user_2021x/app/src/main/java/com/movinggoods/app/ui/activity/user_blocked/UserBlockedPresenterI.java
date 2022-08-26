package com.movinggoods.app.ui.activity.user_blocked;

import com.movinggoods.app.base.MvpPresenter;

public interface UserBlockedPresenterI <V extends UserBlockedView> extends MvpPresenter<V> {
    void getDetailedUserInfo();
}
