package com.movinggoods.app.ui.activity.invite_friend;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.User;

public interface InviteFriendIView extends MvpView {

    void onSuccess(User user);

    void onError(Throwable e);

}
