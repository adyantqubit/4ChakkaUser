package com.movinggoods.app.ui.fragment.past_trip;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Datum;

import java.util.List;


public interface PastTripIView extends MvpView {
    void onSuccess(List<Datum> datumList);

    void onError(Throwable e);
}
