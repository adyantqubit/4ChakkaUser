package com.movinggoods.app.ui.fragment.lost_item;

import com.movinggoods.app.base.MvpPresenter;

import java.util.HashMap;


public interface LostIPresenter<V extends LostIView> extends MvpPresenter<V> {
    void postLostItem(HashMap<String, Object> obj);
}
