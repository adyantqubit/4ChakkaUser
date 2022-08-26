package com.movinggoods.app.ui.activity.upcoming_trip_detail;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Datum;

import java.util.List;

public interface UpcomingTripDetailsIView extends MvpView {

    void onSuccess(List<Datum> upcomingTripDetails);

    void onError(Throwable e);
}
