package com.movinggoods.app.ui.fragment.schedule;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface ScheduleIPresenter<V extends ScheduleIView> extends MvpPresenter<V> {
    void sendRequest(HashMap<String, Object> obj);
}
