package com.movinggoods.app.ui.activity.coupon;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.PromoResponse;

public interface CouponIView extends MvpView {
    void onSuccess(PromoResponse object);

    void onError(Throwable e);
}
