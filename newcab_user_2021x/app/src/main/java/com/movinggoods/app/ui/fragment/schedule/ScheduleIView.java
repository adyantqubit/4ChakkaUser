package com.movinggoods.app.ui.fragment.schedule;

import com.movinggoods.app.base.MvpView;


public interface ScheduleIView extends MvpView {
    void onSuccess(Object object);

    void onError(Throwable e);
}
