package com.movinggoods.app.ui.fragment.upcoming_trip;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface UpcomingTripIPresenter<V extends UpcomingTripIView> extends MvpPresenter<V> {
    void upcomingTrip();

    void cancelRequest(HashMap<String, Object> params);
}
