package com.movinggoods.app.ui.activity.notification_manager;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.NotificationManager;

import java.util.List;

public interface NotificationManagerIView extends MvpView {

    void onSuccess(List<NotificationManager> notificationManager);

    void onError(Throwable e);

}