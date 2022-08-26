package com.movinggoods.app.ui.activity.notification_manager;

import com.movinggoods.app.base.MvpPresenter;

public interface NotificationManagerIPresenter<V extends NotificationManagerIView> extends MvpPresenter<V> {
    void getNotificationManager();
}
