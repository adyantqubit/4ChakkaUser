package com.movinggoods.app.ui.fragment.searching;

import com.movinggoods.app.base.MvpView;

public interface SearchingIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);
}
