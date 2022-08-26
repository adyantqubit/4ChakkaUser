package com.movinggoods.app.ui.activity.help;


import com.movinggoods.app.base.MvpPresenter;


public interface HelpIPresenter<V extends HelpIView> extends MvpPresenter<V> {
    void help();
}
