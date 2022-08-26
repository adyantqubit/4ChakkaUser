package com.movinggoods.app.ui.fragment.upcoming_trip;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Datum;

import java.util.List;


public interface UpcomingTripIView extends MvpView {
    void onSuccess(List<Datum> datumList);

    void onSuccess(Object object);

    void onError(Throwable e);
}
