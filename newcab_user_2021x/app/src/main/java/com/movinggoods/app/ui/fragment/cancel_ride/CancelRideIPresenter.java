package com.movinggoods.app.ui.fragment.cancel_ride;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface CancelRideIPresenter<V extends CancelRideIView> extends MvpPresenter<V> {
    void cancelRequest(HashMap<String, Object> params);
    void getUserInfo();
    void getReasons();
}
