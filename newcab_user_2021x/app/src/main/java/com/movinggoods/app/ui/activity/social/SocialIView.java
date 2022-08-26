package com.movinggoods.app.ui.activity.social;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Token;


public interface SocialIView extends MvpView {
    void onSuccess(Token token);

    void onError(Throwable e);
}
