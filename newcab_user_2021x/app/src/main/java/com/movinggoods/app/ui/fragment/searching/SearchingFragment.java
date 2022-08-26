package com.movinggoods.app.ui.fragment.searching;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import android.view.View;
import android.widget.Toast;

import com.movinggoods.app.MvpApplication;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseBottomSheetDialogFragment;
import com.movinggoods.app.data.network.model.Datum;
import com.movinggoods.app.ui.activity.main.MainActivity;

import java.util.HashMap;
import java.util.Objects;

import butterknife.ButterKnife;
import butterknife.OnClick;
import es.dmoral.toasty.Toasty;

import static com.movinggoods.app.MvpApplication.DATUM;
import static com.movinggoods.app.common.Constants.BroadcastReceiver.INTENT_FILTER;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.DEST_ADD;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.DEST_LAT;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.DEST_LONG;
import static com.movinggoods.app.common.Constants.Status.EMPTY;

public class SearchingFragment extends BaseBottomSheetDialogFragment implements SearchingIView {
boolean cancelClicked=false;
    private SearchingPresenter<SearchingFragment> presenter = new SearchingPresenter<>();

    public SearchingFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(BottomSheetDialogFragment.STYLE_NORMAL, R.style.CustomBottomSheetDialogTheme);
    }

    @Override
    public int getLayoutId() {
        return R.layout.fragment_searching;
    }

    @Override
    public void initView(View view) {
        MainActivity.flagSearching=true;
        setCancelable(false);
        getDialog().setOnShowListener(dialog -> {
            BottomSheetDialog d = (BottomSheetDialog) dialog;
            View bottomSheetInternal = d.findViewById(R.id.design_bottom_sheet);
            BottomSheetBehavior.from(bottomSheetInternal).setState(BottomSheetBehavior.STATE_EXPANDED);
        });
        ButterKnife.bind(this, view);
        presenter.attachView(this);

    }


    @Override
    public void onDestroyView() {
//        if(cancelClicked==false)
//            Toasty.info(getContext(),"All providers are busy at this moment. Please try again.", Toast.LENGTH_LONG).show();
        super.onDestroyView();
    }

    @OnClick(R.id.cancel)
    public void onViewClicked() {
        alertCancel();
    }

    private void alertCancel() {
        new AlertDialog.Builder(getContext(),R.style.AlertDialogCustom)
                .setMessage(R.string.are_sure_you_want_to_cancel_the_request)
                .setCancelable(true)
                .setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    cancelClicked=true;
                    if (DATUM != null) {
                        showLoading();
                        Datum datum = DATUM;
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("request_id", datum.getId());
                        /**
                         * Added by- Ashish on 05-07-2022
                         * Reason- It will send additional parameter to request to tell the backend that user has canceled
                         *         the request before driver has accepted it.
                         */
                        map.put("request_cancel_status","searching");
                        map.put("mystatus","CANCELLED");
                        /**
                         * End of code addition
                         */

                        presenter.cancelRequest(map);
                    }
                }).setNegativeButton(getString(R.string.no), (dialog, which) -> dialog.cancel())
                .show();
    }

    @Override
    public void onSuccess(Object object) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        MvpApplication.RIDE_REQUEST.remove(DEST_ADD);
        MvpApplication.RIDE_REQUEST.remove(DEST_LAT);
        MvpApplication.RIDE_REQUEST.remove(DEST_LONG);

        baseActivity().sendBroadcast(new Intent(INTENT_FILTER));
        ((MainActivity) Objects.requireNonNull(getContext())).changeFlow("CANCELLED");
        dismissAllowingStateLoss();
    }

    @Override
    public void onError(Throwable e) {
        handleError(e);
        baseActivity().sendBroadcast(new Intent(INTENT_FILTER));
        ((MainActivity) Objects.requireNonNull(getContext())).changeFlow(EMPTY);
    }
}
