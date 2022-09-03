/**
 * Created by Ashish Dewangan on 31-08-2022
 * Reason: to implement the logic for listing ongoing rides
 */
package com.movinggoods.app.ui.activity.ongoing_rides;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Datum;

import java.util.List;

public interface OngoingRideDetailsIView extends MvpView {

    void onSuccess(List<Datum> ongoingRideDetails);

    void onError(Throwable e);
}
