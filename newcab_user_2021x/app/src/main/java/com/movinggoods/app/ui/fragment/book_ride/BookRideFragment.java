package com.movinggoods.app.ui.fragment.book_ride;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.movinggoods.app.data.network.model.User;
import com.movinggoods.app.ui.activity.user_blocked.UserBlocked;
import com.rbrooks.indefinitepagerindicator.IndefinitePagerIndicator;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.base.BaseFragment;
import com.movinggoods.app.common.Constants;
import com.movinggoods.app.common.CustomDialog;
import com.movinggoods.app.common.EqualSpacingItemDecoration;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.APIClient;
import com.movinggoods.app.data.network.model.EstimateFare;
import com.movinggoods.app.data.network.model.PromoList;
import com.movinggoods.app.data.network.model.PromoResponse;
import com.movinggoods.app.data.network.model.Provider;
import com.movinggoods.app.data.network.model.Service;
import com.movinggoods.app.ui.activity.main.MainActivity;
import com.movinggoods.app.ui.activity.payment.PaymentActivity;
import com.movinggoods.app.ui.adapter.CouponAdapter;
import com.movinggoods.app.ui.adapter.ServiceAdapter;
import com.movinggoods.app.ui.fragment.RateCardFragment;
import com.movinggoods.app.ui.fragment.schedule.ScheduleFragment;
import com.movinggoods.app.ui.fragment.service.ServiceTypesFragment;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import es.dmoral.toasty.Toasty;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.movinggoods.app.MvpApplication.RIDE_REQUEST;
import static com.movinggoods.app.MvpApplication.isCard;
import static com.movinggoods.app.MvpApplication.isCash;
import static com.movinggoods.app.MvpApplication.isDebitMachine;
import static com.movinggoods.app.common.Constants.BroadcastReceiver.INTENT_FILTER;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.CARD_ID;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.CARD_LAST_FOUR;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.DISTANCE_VAL;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.PAYMENT_MODE;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.SERVICE_REQUIRED;
import static com.movinggoods.app.common.Constants.RIDE_REQUEST.SERVICE_TYPE;
import static com.movinggoods.app.data.SharedHelper.getKey;
import static com.movinggoods.app.data.SharedHelper.putKey;
import static com.movinggoods.app.ui.activity.payment.PaymentActivity.PICK_PAYMENT_METHOD;

public class BookRideFragment extends BaseFragment implements BookRideIView {

    Unbinder unbinder;
    @BindView(R.id.schedule_ride)
    Button scheduleRide;
    //added bu ashish
    @BindView(R.id.cancel_estimation)
    Button cancelEstimation;
    //end of code addition
    @BindView(R.id.ride_now)
    Button rideNow;
    @BindView(R.id.tvEstimatedFare)
    TextView tvEstimatedFare;
    @BindView(R.id.tv_baserate)
    TextView tv_baserate;
    @BindView(R.id.tv_fixedrate)
    TextView tv_fixedrate;
    @BindView(R.id.textView12)
    TextView time;

    @BindView(R.id.use_wallet)
    CheckBox useWallet;
    @BindView(R.id.estimated_image)
    ImageView estimatedImage;
    @BindView(R.id.view_coupons)
    TextView viewCoupons;
    @BindView(R.id.estimated_payment_mode)
    TextView estimatedPaymentMode;
    @BindView(R.id.tv_change)
    TextView tvChange;
    @BindView(R.id.wallet_balance)
    TextView walletBalance;
    @BindView(R.id.llEstimatedFareContainer)
    LinearLayout llEstimatedFareContainer;
    /**
     * Added by Ashish on 10-10-2022
     * Issue No- Chakka-145
     * Reason - to add goods type option at the time of booking
     */
    @BindView(R.id.goods_spinner)
    Spinner goodsSpinner;
    @BindView(R.id.goods_type_other)
    EditText goodsTypeOther;
    /**
     * End of code addition
     */
    private int lastSelectCoupon = 0;
    private String mCouponStatus;
    private String paymentMode;
    private Double estimatedFare = 0.00;
    public Double eestimatedFare = 0.00;
    String receiversPhoneNo=null;
    private BookRidePresenter<BookRideFragment> presenter = new BookRidePresenter<>();
    private CouponListener mCouponListener = new CouponListener() {
        @Override
        public void couponClicked(int pos, PromoList promoList, String promoStatus) {
            int ii = estimatedFare.intValue();
            if (!promoStatus.equalsIgnoreCase(getString(R.string.remove))) {
                lastSelectCoupon = promoList.getId();
                viewCoupons.setText(promoList.getPromoCode());
                viewCoupons.setTextColor(getResources().getColor(R.color.colorAccent));
                viewCoupons.setBackgroundResource(R.drawable.coupon_transparent);
                mCouponStatus = viewCoupons.getText().toString();
                Double discountFare = (estimatedFare * promoList.getPercentage()) / 100;
                int i = discountFare.intValue();


                if (discountFare > promoList.getMaxAmount()) {
                    tvEstimatedFare.setText(String.format("%s", SharedHelper.getKey(getContext(), "currency") + " " +(ii - (int) promoList.getMaxAmount())));

                } else {
                    tvEstimatedFare.setText(String.format("%s", SharedHelper.getKey(getContext(), "currency") + " " +(ii - i)));
                }
            } else {
                scaleView(viewCoupons, 0f, 0.9f);
                viewCoupons.setText(getString(R.string.view_coupon));
                viewCoupons.setBackgroundResource(R.drawable.button_round_accent);
                viewCoupons.setTextColor(getResources().getColor(R.color.white));
                mCouponStatus = viewCoupons.getText().toString();
                tvEstimatedFare.setText(String.format("%s", String.format("%s", SharedHelper.getKey(getContext(), "currency")+ " " + ii)));
            }
        }
    };

    public BookRideFragment(){

    }

    @Override
    public int getLayoutId() {
        return R.layout.fragment_book_ride;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View initView(View view)
    {
        unbinder = ButterKnife.bind(this, view);
        presenter.attachView(this);
        Bundle args = getArguments();
        presenter.services();
        customDialog=new CustomDialog(getContext());
        hideLoading();
        scaleView(viewCoupons, 0f, 0.9f);
        //added bu ashish
        //reason- implemented cancel button on estimated fare page
        cancelEstimation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getActivity(), "Cancelled", Toast.LENGTH_SHORT).show();
                getActivity().onBackPressed();
            }
        });

        /**
         * Added by Ashish on 10-10-2022
         * Issue No- Chakka-145
         * Reason - to add goods type option at the time of booking
         */
        ArrayAdapter<CharSequence> adapter=ArrayAdapter.createFromResource(getContext(),R.array.goods_types,android.R.layout.simple_spinner_dropdown_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        goodsSpinner.setAdapter(adapter);

        goodsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(goodsSpinner.getSelectedItem().toString().equals("Others")){
                    goodsTypeOther.setVisibility(View.VISIBLE);
                }else{
                    goodsTypeOther.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        /**
         * End of code addition
         */

        // end of code additon
        return view;
    }

    private void setDataOnUi(String servicename,Service serviy, EstimateFare fare)
    {
        if (servicename != null) {
            String serviceName = servicename;
            Service service = serviy;
            EstimateFare estimateFare = fare;

//            estimatedPaymentMode.setText(SharedHelper.getKey());
            tv_baserate.setText(SharedHelper.getKey(getContext(), "currency") + " " +fare.getBasePrice()+"");
            tv_fixedrate.setText(fare.getDistance()+" km");
          time.setText(fare.getTime()+"");

           // time.setText("Pawan");
            double walletAmount = Objects.requireNonNull(estimateFare).getWalletBalance();
            if (serviceName != null && !serviceName.isEmpty()) {
                Glide
                        .with(Objects.requireNonNull(getContext()))
                        .load(BuildConfig.BASE_IMAGE_URL+Objects.requireNonNull(service).getImage())
                        .apply(RequestOptions
                                .placeholderOf(R.drawable.ic_car)

                                .override(100, 100)
                                .error(R.drawable.ic_car))
                        .into(estimatedImage);
                estimatedFare = estimateFare.getEstimatedFare();
                int ii = estimatedFare.intValue();
                tvEstimatedFare.setText(SharedHelper.getKey(getContext(), "currency") + " " +(ii));

                if (walletAmount <= 0) {
                    useWallet.setVisibility(View.GONE);
                    walletBalance.setVisibility(View.GONE);
                } else {
                    /**
                     * Commented by Manisha date-15/01/2023
                     * Reason - To hide use_wallet checkbox
                     */
                    // useWallet.setVisibility(View.VISIBLE);
                    // walletBalance.setVisibility(View.VISIBLE);
                    /**
                     * End of comment
                     */

                    /**
                     * Added by Manisha date-15/01/2023
                     * Reason - To hide use_wallet checkbox
                     */
                    useWallet.setVisibility(View.GONE);
                    walletBalance.setVisibility(View.GONE);
                    /**
                     * End of added code
                     */

                    Double d = Double.parseDouble(String.valueOf(walletAmount));
                    int i = d.intValue();
                    /**Commented by-Ashish on 06-07-2022
                     * Reason it show int value on wallet rather than double
                      */
                    //walletBalance.setText(SharedHelper.getKey(getContext(), "currency") + " " + i);
                    /**
                     * End of comment
                     */
                    walletBalance.setText(SharedHelper.getKey(getContext(), "currency") + " " + d);

                }
                RIDE_REQUEST.put(DISTANCE_VAL, estimateFare.getDistance());
            }
        }

    }

    public void scaleView(View v, float startScale, float endScale) {
        Animation anim = new ScaleAnimation(
                1f, 1f, // Start and end values for the X axis scaling
                startScale, endScale, // Start and end values for the Y axis scaling
                Animation.RELATIVE_TO_SELF, 0f, // Pivot point of X scaling
                Animation.RELATIVE_TO_SELF, 1f); // Pivot point of Y scaling
        anim.setFillAfter(true); // Needed to keep the result of the animation
        anim.setDuration(1000);
        v.startAnimation(anim);
    }

    @Override
    public void onDestroyView() {
        presenter.onDetach();
        super.onDestroyView();
    }

    @SuppressLint("NonConstantResourceId")
    @OnClick({R.id.schedule_ride, R.id.ride_now, R.id.view_coupons, R.id.tv_change})
//    @OnClick({R.id.ride_now, R.id.view_coupons, R.id.tv_change})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.schedule_ride:

                ((MainActivity) Objects.requireNonNull(getActivity())).changeFragment(new ScheduleFragment());
                break;
            case R.id.ride_now:
                //Commented by Manisha Date-10/08/2022
//                if (Objects.requireNonNull(RIDE_REQUEST.get(PAYMENT_MODE)).toString()
//                        .equals(Constants.PaymentMode.CARD)) {
//
//                    if (RIDE_REQUEST.containsKey(CARD_LAST_FOUR))
//                        sendRequest();
//                    else
//                        Toast.makeText(getActivity().getApplicationContext(),
//                                        getResources().getString(R.string.choose_card), Toast.LENGTH_SHORT)
//                                .show();
//                }

                /**
                 * Added by Manisha date-02/10/2022
                 */
                presenter.getUserInfo();
                /**
                 * End of added code
                 */


                //Added by Manisha Date-10/08/2022
//            if(!Objects.isNull(RIDE_REQUEST.get(PAYMENT_MODE))){
//                if (Objects.requireNonNull(RIDE_REQUEST.get(PAYMENT_MODE)).toString()
//                        .equals(Constants.PaymentMode.CARD)) {
//
//                    if (RIDE_REQUEST.containsKey(CARD_LAST_FOUR)) {
//
//                        sendRequest();
//                    }
//                    else {
//                        Toast.makeText(getActivity().getApplicationContext(),
//                                        getResources().getString(R.string.choose_card), Toast.LENGTH_SHORT)
//                                .show();
//                    }
//                }
//                else  if (Objects.requireNonNull(RIDE_REQUEST.get(PAYMENT_MODE)).toString()
//                        .equals(Constants.PaymentMode.CASH)) {
//                        sendRequest();
//                }
//            } else {
//                sendRequest();
//            }
                break;
            case R.id.view_coupons:
                
              Toasty.info(getContext(),"This feature is under development",Toast.LENGTH_LONG).show();
                

                
              //  showLoading();
               // try {
              //      presenter.getCouponList();
              //  } catch (Exception e) {
              //      e.printStackTrace();
               //     try {
               //         hideLoading();
               //     } catch (Exception e1) {
               //         e1.printStackTrace();
                //    }
               // }
               
                break;
            case R.id.tv_change:
                ((MainActivity) Objects.requireNonNull(getActivity())).updatePaymentEntities();
                startActivityForResult(new Intent(getActivity(), PaymentActivity.class), PICK_PAYMENT_METHOD);
                break;
        }
    }

    private Dialog couponDialog(PromoResponse promoResponse) {
        BottomSheetDialog couponDialog = new BottomSheetDialog(Objects.requireNonNull(getContext()), R.style.SheetDialog);
        couponDialog.setCanceledOnTouchOutside(true);
        couponDialog.setCancelable(true);
        couponDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        couponDialog.setContentView(R.layout.activity_coupon_dialog);
        RecyclerView couponView = couponDialog.findViewById(R.id.coupon_rv);
        IndefinitePagerIndicator indicator = couponDialog.findViewById(R.id.recyclerview_pager_indicator);
        List<PromoList> couponList = promoResponse.getPromoList();
        if (couponList != null && !couponList.isEmpty()) {
            CouponAdapter couponAdapter = new CouponAdapter(getActivity(), couponList,
                    mCouponListener, couponDialog, lastSelectCoupon, mCouponStatus);
            assert couponView != null;
            couponView.setLayoutManager(new LinearLayoutManager(getActivity(),
                    LinearLayoutManager.HORIZONTAL, false));
            couponView.setItemAnimator(new DefaultItemAnimator());
            couponView.addItemDecoration(new EqualSpacingItemDecoration(16,
                    EqualSpacingItemDecoration.HORIZONTAL));
            Objects.requireNonNull(indicator).attachToRecyclerView(couponView);
            couponView.setAdapter(couponAdapter);
            couponAdapter.notifyDataSetChanged();
        }
        couponDialog.setOnKeyListener((dialogInterface, keyCode, keyEvent) -> {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                new BottomSheetDialog(getContext()).dismiss();
                Log.d("TAG", "--------- Do Something -----------");
                return true;
            }
            return false;
        });
        Window window = couponDialog.getWindow();
        assert window != null;
        WindowManager.LayoutParams param = window.getAttributes();
        param.gravity = Gravity.CENTER | Gravity.CENTER_HORIZONTAL;
        window.setAttributes(param);
        window.setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL);
        couponDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        return couponDialog;
    }
/**
 * Commented by Ashish on 29-08-2022
 * Reason- To implement receiver's phone number option at the time of booking of ride
 */

//    public void sendRequest() {
//        HashMap<String, Object> map = new HashMap<>(RIDE_REQUEST);
//        map.put("use_wallet", useWallet.isChecked() ? 1 : 0);
//        map.put("promocode_id", lastSelectCoupon);
//        map.put("service_required", "none");
//        map.put("estimated_fare", estimatedFare.intValue());
//        if (paymentMode != null && !paymentMode.equalsIgnoreCase("")){
//            map.put("payment_mode", paymentMode);
//        }
//
//        else
//        {
//            map.put("payment_mode", "CASH");
//        }
//        showLoading();
//        try {
//            presenter.rideNow(map);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
    /**
     * End of comment
      */

    /**
     * Added by Ashish on 29-08-2022
     * Reason- Implemented to provide receivers phone no at booking time
     */
    public void sendRequest() {

        final EditText receiversContact = new EditText(getContext());

        receiversContact.setFilters(new InputFilter[] {new InputFilter.LengthFilter(10)});
        final AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setTitle("Contact information")
                .setMessage("Enter Receiver's Contact Number")
                .setPositiveButton("Done", null)
                .setNegativeButton("Skip", null)
                .setView(receiversContact)
                .setIcon(R.drawable.com_accountkit_get_call)
                .show();

        Button positiveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        positiveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (receiversContact.getText().toString().trim().isEmpty()) {
                    Toasty.info(getContext(),"Please Enter Receiver's Phone Number",Toast.LENGTH_LONG).show();
                    receiversContact.requestFocus();


                }
                else if (receiversContact.getText().toString().length()<10) {
                    Toasty.info(getContext(),"Please enter valid 10 digit phone number",Toast.LENGTH_LONG).show();
                    receiversContact.requestFocus();
                }
                else if(!receiversContact.getText().toString().matches( "^[0-9]+$" )){
                    Toasty.info(getContext(),"Please enter valid 10 digit numeric number",Toast.LENGTH_LONG).show();
                    receiversContact.requestFocus();

                }
                else {

                    receiversPhoneNo = receiversContact.getText().toString();
                    HashMap<String, Object> map = new HashMap<>(RIDE_REQUEST);
                    map.put("use_wallet", useWallet.isChecked() ? 1 : 0);
                    map.put("promocode_id", lastSelectCoupon);
                    map.put("service_required", "none");
                    map.put("estimated_fare", estimatedFare.intValue());
                    map.put("receiver_contact", (receiversPhoneNo != null ? receiversPhoneNo : ""));

                    if (paymentMode != null && !paymentMode.equalsIgnoreCase("")) {
                        map.put("payment_mode", paymentMode);
                    } else {
                        map.put("payment_mode", "CASH");
                    }
                    /**
                     * Added by Ashish on 10-10-2022
                     * Issue No- Chakka-145
                     * Reason - to add goods type option at the time of booking
                     */
                    boolean canRide=false;


                        if(goodsSpinner.getSelectedItem().toString().equals("Others")){
                            if(goodsTypeOther.getText().toString().isEmpty()){
                                canRide=false;
                            }else{
                                map.put("goods_type", goodsTypeOther.getText().toString());
                                canRide=true;
                            }
                        }else {
                            if(goodsSpinner.getSelectedItem().toString().equalsIgnoreCase("Select Goods Type")){
                                canRide=false;
                            }
                            else{
                                    map.put("goods_type", goodsSpinner.getSelectedItem().toString());
                                    canRide=true;
                            }
                        }

                    /**
                     * End of code addition
                     */
                    /**
                     * Commented and Modified by Ashish on 10-10-2022
                     * Issue No- Chakka-145
                     * Reason - to add goods type option at the time of booking
                     */
//                    showLoading();
//                    try {
//                        dialog.dismiss();
//                        presenter.rideNow(map);
//
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
                    if(canRide) {
                        showLoading();
                        try {
                            dialog.dismiss();
                            presenter.rideNow(map);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }else{
                        Toasty.error(getContext(),"Please Enter type of goods.",Toast.LENGTH_LONG).show();
                        dialog.dismiss();
                    }
                    /**
                     * End of code modification
                     */
                }
            }
        });

        Button negativeButton = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
        negativeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HashMap<String, Object> map = new HashMap<>(RIDE_REQUEST);
                map.put("use_wallet", useWallet.isChecked() ? 1 : 0);
                map.put("promocode_id", lastSelectCoupon);
                map.put("service_required", "none");
                map.put("estimated_fare", estimatedFare.intValue());

                if (paymentMode != null && !paymentMode.equalsIgnoreCase("")){
                    map.put("payment_mode", paymentMode);
                }else{
                    map.put("payment_mode", "CASH");
                }

                /**
                 * Added by Ashish on 10-10-2022
                 * Issue No- Chakka-145
                 * Reason - to add goods type option at the time of booking
                 */
                boolean canRide=false;
                if(goodsSpinner.getSelectedItem().toString().equals("Others")){
                    if(goodsTypeOther.getText().toString().isEmpty()){
                        canRide=false;
                    }else{
                        map.put("goods_type", goodsTypeOther.getText().toString());
                        canRide=true;
                    }
                }else {
                    if(goodsSpinner.getSelectedItem().toString().equalsIgnoreCase("Select Goods Type")){
                        canRide=false;
                    }
                    else{
                        map.put("goods_type", goodsSpinner.getSelectedItem().toString());
                        canRide=true;
                    }
                }

                /**
                 * End of code addition
                 */
                /**
                 * Commented and Modified by Ashish on 10-10-2022
                 * Issue No- Chakka-145
                 * Reason - to add goods type option at the time of booking
                 */
//                    showLoading();
//                    try {
//                        dialog.dismiss();
//                        presenter.rideNow(map);
//
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
                if(canRide) {
                    showLoading();
                    try {
                        dialog.dismiss();
                        presenter.rideNow(map);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    Toasty.error(getContext(),"Please Enter type of goods.",Toast.LENGTH_LONG).show();
                    dialog.dismiss();
                }
                /**
                 * End of code modification
                 */
            }
        });
    }

    /**
     * End of code addition
     */

    @Override
    public void onSuccess(@NonNull Object object) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        baseActivity().sendBroadcast(new Intent(INTENT_FILTER));
    }

    @Override
    public void onError(Throwable e) {
        handleError(e);
    }

    @Override
    public void onSuccessCoupon(PromoResponse promoResponse) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        if (promoResponse != null && promoResponse.getPromoList() != null
                && !promoResponse.getPromoList().isEmpty()) couponDialog(promoResponse).show();
        else Toast.makeText(baseActivity(), "Coupons Unavailable", Toast.LENGTH_SHORT).show();
    }
    ServiceAdapter adapter;
    List<Service> mServices = new ArrayList<>();
    CustomDialog customDialog;
    @Override
    public void onSuccess(List<Service> serviceList) {
        try {
            customDialog.dismiss();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        if (serviceList != null && !serviceList.isEmpty()) {
            RIDE_REQUEST.put(SERVICE_TYPE, 1);
            RIDE_REQUEST.put(SERVICE_REQUIRED, "none");
            RIDE_REQUEST.put("rental_hours", 0);
            mServices.clear();
            mServices.addAll(serviceList);

            try {
                AsyncTask.execute(() -> {
                    for (Service s : mServices) {
                        String key = getNameResult(s.getName()) + s.getId();
                        if (!TextUtils.isEmpty(s.getMarker()))
                            if (TextUtils.isEmpty(getKey(Objects.requireNonNull(getActivity()), key))) {
                                Bitmap b = ((BaseActivity) getActivity()).getBitmapFromURL(s.getMarker());
                                Log.e("get image", String.valueOf(b));
                                if (b != null)
                                    putKey(Objects.requireNonNull(this.getContext()), key,  encodeBase64(b));
                            }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }

            adapter = new ServiceAdapter(getActivity(), mServices, mListener, null, mEstimateFare);
            serviceRv.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
            // serviceRv.setItemAnimator(new DefaultItemAnimator());
            serviceRv.addItemDecoration(new EqualSpacingItemDecoration(16, EqualSpacingItemDecoration.HORIZONTAL));
            serviceRv.setAdapter(adapter);

            if (adapter != null) {
                Service mService = adapter.getSelectedService();
                if (mService != null) RIDE_REQUEST.put(SERVICE_TYPE, mService.getId());
            }
            mListener.whenClicked(0);

        }
    }

    /**
     * Added by Manisha Date-02/10/2022
     *
     */
    @Override
    public void onSuccess(User user) {
        String userStatus=user.getBlocked();
        if(userStatus.equals("1")){
            try {
                startActivity(new Intent(getContext(), UserBlocked.class));
                //finish();
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }else{
            if(!Objects.isNull(RIDE_REQUEST.get(PAYMENT_MODE))){
                if (Objects.requireNonNull(RIDE_REQUEST.get(PAYMENT_MODE)).toString()
                        .equals(Constants.PaymentMode.CARD)) {

                    if (RIDE_REQUEST.containsKey(CARD_LAST_FOUR)) {

                        sendRequest();
                    }
                    else {
                        Toast.makeText(getActivity().getApplicationContext(),
                                        getResources().getString(R.string.choose_card), Toast.LENGTH_SHORT)
                                .show();
                    }
                }
                else  if (Objects.requireNonNull(RIDE_REQUEST.get(PAYMENT_MODE)).toString()
                        .equals(Constants.PaymentMode.CASH)) {
                    sendRequest();
                }
            } else {
                sendRequest();
            }
        }
    }

    /**
     * End of added code
     */

    private EstimateFare mEstimateFare;
    private boolean isFromAdapter = true;
    private int servicePos = 0;
    private ServiceTypesFragment.ServiceListener mListener = pos -> {
        isFromAdapter = true;
        servicePos = pos;
        String key = getNameResult(mServices.get(pos).getName() )+ mServices.get(pos).getId();
        RIDE_REQUEST.put(SERVICE_TYPE, mServices.get(pos).getId());

        estimatedApiCall();
        List<Provider> providers = new ArrayList<>();

//        for (Provider provider : getProviders(Objects.requireNonNull(getActivity())))
//            if (provider.getProviderService().getServiceTypeId() == mServices.get(pos).getId())
//                providers.add(provider);

        ((MainActivity) getActivity()).addSpecificProviders(providers, key);

    };
    private double walletAmount;
    private void estimatedApiCall() {
        Call<EstimateFare> call = APIClient.getAPIClient().estimateFare(RIDE_REQUEST);
        call.enqueue(new Callback<EstimateFare>() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onResponse(@NonNull Call<EstimateFare> call,
                                   @NonNull Response<EstimateFare> response) {
                if (BookRideFragment.this.isVisible()) {
                    customDialog.dismiss();
                    if (response.body() != null) {
                        EstimateFare estimateFare = response.body();

                        RateCardFragment.SERVICE = estimateFare.getService();
                        mEstimateFare = estimateFare;
                        walletAmount = estimateFare.getWalletBalance();
                        if (getContext() != null)
                            putKey(getContext(), "wallet", String.valueOf(estimateFare.getWalletBalance()));


                        Service service = adapter.getSelectedService();
                        if (service != null)
                        {
                            RIDE_REQUEST.put(SERVICE_TYPE, service.getId());

                            isFromAdapter = false;
                            Bundle bundle = new Bundle();
                            bundle.putString("service_name", getNameResult(service.getName()));
                            bundle.putSerializable("mService", service);
                            bundle.putSerializable("estimate_fare", estimateFare);
                            bundle.putDouble("use_wallet", walletAmount);
                            BookRideFragment bookRideFragment = new BookRideFragment();
                            bookRideFragment.setArguments(bundle);
                            setDataOnUi(getNameResult(service.getName()),service,estimateFare);


                        }

                    } else if (response.raw().code() == 500) try {
                        JSONObject object = new JSONObject(response.errorBody().string());
                        if (object.has("error"))
                            Toasty.error(baseActivity(), object.optString("error"), Toast.LENGTH_SHORT).show();
                    } catch (Exception exp) {
                        exp.printStackTrace();
                    }
                }
            }

            @Override
            public void onFailure(@NonNull Call<EstimateFare> call, @NonNull Throwable t) {
                onErrorBase(t);
            }
        });
    }

    @BindView(R.id.service_rv)
    RecyclerView serviceRv;

    public String encodeBase64(Bitmap image) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.PNG, 100, baos);
        return Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_PAYMENT_METHOD && resultCode == Activity.RESULT_OK) {
            RIDE_REQUEST.put(PAYMENT_MODE, data.getStringExtra("payment_mode"));
            paymentMode = data.getStringExtra("payment_mode");

            System.out.println("RRR PAMENT_MODE = " + data.getStringExtra("payment_mode"));

            if (data.getStringExtra("payment_mode").equals("CARD")) {
                RIDE_REQUEST.put(CARD_ID, data.getStringExtra("card_id"));
                RIDE_REQUEST.put(CARD_LAST_FOUR, data.getStringExtra("card_last_four"));
            }
            initPayment(estimatedPaymentMode);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        initPayment(estimatedPaymentMode);
        tvChange.setVisibility((!isCard && !isDebitMachine) && isCash ? View.GONE : View.VISIBLE);
    }

    public interface CouponListener {
        void couponClicked(int pos, PromoList promoList, String promoStatus);
    }
}
