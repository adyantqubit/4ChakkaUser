package com.movinggoods.app.ui.activity.user_blocked;
import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.User;

public interface UserBlockedView extends MvpView {
    void onSuccess(User user);
    void onError1(Throwable e);
}