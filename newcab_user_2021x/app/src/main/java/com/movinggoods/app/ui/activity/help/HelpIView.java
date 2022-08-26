package com.movinggoods.app.ui.activity.help;

import com.movinggoods.app.base.MvpView;
import com.movinggoods.app.data.network.model.Help;

public interface HelpIView extends MvpView {

    void onSuccess(Help help);

    void onError(Throwable e);
}
