package com.movinggoods.app.ui.activity.rental;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.EstimateFare;
import com.movinggoods.app.data.network.model.Service;

import java.util.List;

public interface RentBookingIView extends MvpView {

    void onSuccess(List<Service> services);

    void onSuccessRequest(Object object);

    void onSuccess(EstimateFare estimateFare);

}