package com.movinggoods.app.ui.activity.location_pick;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.AddressResponse;


public interface LocationPickIView extends MvpView {

    void onSuccess(AddressResponse address);

    void onError(Throwable e);
}
