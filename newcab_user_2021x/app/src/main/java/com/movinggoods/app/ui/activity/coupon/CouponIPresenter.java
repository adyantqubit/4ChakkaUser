package com.movinggoods.app.ui.activity.coupon;

import com.movinggoods.app.base.MvpPresenter;

public interface CouponIPresenter<V extends CouponIView> extends MvpPresenter<V> {
    void coupon();
}
