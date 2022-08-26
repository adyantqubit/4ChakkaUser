package com.movinggoods.app.ui.fragment.past_trip;

import com.movinggoods.app.base.MvpPresenter;

public interface PastTripIPresenter<V extends PastTripIView> extends MvpPresenter<V> {
    void pastTrip();
}
