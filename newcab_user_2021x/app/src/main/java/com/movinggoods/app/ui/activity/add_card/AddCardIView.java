package com.movinggoods.app.ui.activity.add_card;

import com.movinggoods.app.base.MvpView;

public interface AddCardIView extends MvpView {
    void onSuccess(Object card);

    void onError(Throwable e);
}
