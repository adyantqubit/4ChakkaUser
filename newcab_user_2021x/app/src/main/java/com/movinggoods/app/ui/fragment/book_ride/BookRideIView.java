package com.movinggoods.app.ui.fragment.book_ride;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.PromoResponse;
import com.movinggoods.app.data.network.model.Service;
import com.movinggoods.app.data.network.model.User;

import java.util.List;


public interface BookRideIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);

    void onSuccessCoupon(PromoResponse promoResponse);
    void onSuccess(List<Service> serviceList);

    void onSuccess(User user);
}
