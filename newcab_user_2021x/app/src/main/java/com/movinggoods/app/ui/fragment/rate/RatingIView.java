package com.movinggoods.app.ui.fragment.rate;

import com.movinggoods.app.base.MvpView;


public interface RatingIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);
}
