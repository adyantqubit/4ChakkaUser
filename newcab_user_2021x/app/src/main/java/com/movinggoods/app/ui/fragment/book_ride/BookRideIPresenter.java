package com.movinggoods.app.ui.fragment.book_ride;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface BookRideIPresenter<V extends BookRideIView> extends MvpPresenter<V> {
    void rideNow(HashMap<String, Object> obj);

    void getCouponList();

    void services();
    void getUserInfo();
}
