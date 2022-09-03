package com.movinggoods.app.ui.fragment.cancel_ride;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.CancelResponse;
import com.movinggoods.app.data.network.model.User;

import java.util.List;

public interface CancelRideIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);

    void onSuccess(User user);


    void onSuccess(List<CancelResponse> response);

    void onReasonError(Throwable e);
}
