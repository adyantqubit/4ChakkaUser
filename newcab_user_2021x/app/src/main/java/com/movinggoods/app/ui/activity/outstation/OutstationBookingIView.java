package com.movinggoods.app.ui.activity.outstation;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.EstimateFare;
import com.movinggoods.app.ui.adapter.ServiceAdapterSingle;

public interface OutstationBookingIView extends MvpView {

    void onSuccess(ServiceAdapterSingle adapter);

    void onSuccessRequest(Object object);
    void onSuccess(EstimateFare estimateFare);
}
