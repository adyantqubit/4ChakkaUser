package com.movinggoods.app.ui.fragment.lost_item;

import com.movinggoods.app.base.MvpView;


public interface LostIView extends MvpView{
    void onSuccess(Object object);
    void onError(Throwable e);
}
