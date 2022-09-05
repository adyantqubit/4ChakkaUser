/**
 * Created by Ashish Dewangan on 31-08-2022
 * Reason: to implement the logic for listing ongoing rides
 */
package com.movinggoods.app.ui.activity.ongoing_rides;

import static com.movinggoods.app.MvpApplication.DATUM;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.MvpApplication;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.Datum;
import com.movinggoods.app.data.network.model.Payment;
import com.movinggoods.app.data.network.model.Provider;
import com.movinggoods.app.data.network.model.Rating;
import com.movinggoods.app.data.network.model.ServiceType;
import com.movinggoods.app.ui.activity.past_trip_detail.PastTripDetailActivity;
import com.movinggoods.app.ui.fragment.InvoiceDialogFragment;
import com.movinggoods.app.ui.fragment.dispute.DisputeCallBack;
import com.movinggoods.app.ui.fragment.dispute.DisputeFragment;
import com.movinggoods.app.ui.fragment.dispute_status.DisputeStatusFragment;
import com.movinggoods.app.ui.fragment.past_trip.PastTripFragment;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import de.hdodenhof.circleimageview.CircleImageView;

public class OngoingRideDetailActivity extends BaseActivity implements OngoingRideDetailsIView {

    @BindView(R.id.ongoing_ride_rv)
    RecyclerView ongoingTripRv;
    @BindView(R.id.error_layout)
    LinearLayout errorLayout;
    @BindView(R.id.progress_bar)
    LottieAnimationView progressBar;
    @BindView(R.id.tv_error)
    TextView error;

    private Datum datum;

    @BindView(R.id.loadingImage)
    ImageView loadingImage;
    /**
     * End of code addition
     */
    Unbinder unbinder;

    List<Datum> list = new ArrayList<>();
    TripAdapter adapter;

    private OngoingRideDetailsPresenter<OngoingRideDetailActivity> presenter = new OngoingRideDetailsPresenter();

    @Override
    public int getLayoutId() {
        return R.layout.activity_ongoing_ride_detail;
    }


    @Override
    public void initView() {

        unbinder = ButterKnife.bind(this);
        presenter.attachView(this);
        setTitle("Ongoing Rides");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        error.setText(getString(R.string.no_past_found));
        adapter = new OngoingRideDetailActivity.TripAdapter(list);
        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager
                (this, LinearLayoutManager.VERTICAL, false);
        ongoingTripRv.setLayoutManager(mLayoutManager);
        ongoingTripRv.setAdapter(adapter);
        presenter.getOngoingRideDetails();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                onBackPressed();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
    @Override
    public void onSuccess(List<Datum> datumList) {
        progressBar.setVisibility(View.GONE);
        /**
         * Added by Ashish
         */
        loadingImage.setVisibility(View.GONE);
        /**
         * End of code addition
         */
        list.clear();
        list.addAll(datumList);
        adapter.notifyDataSetChanged();

        if (list.isEmpty()) errorLayout.setVisibility(View.VISIBLE);
        else errorLayout.setVisibility(View.GONE);
    }

    @Override
    public void onError(Throwable e) {
        progressBar.setVisibility(View.GONE);
        /**
         * Added by Ashish
         *
         */
        loadingImage.setVisibility(View.GONE);
        /**
         * End of code addition
         */
        handleError(e);
    }


    private class TripAdapter extends RecyclerView.Adapter<OngoingRideDetailActivity.TripAdapter.MyViewHolder> {

        private List<Datum> list;
        private Context mContext;

        private TripAdapter(List<Datum> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public OngoingRideDetailActivity.TripAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            mContext = parent.getContext();
            return new OngoingRideDetailActivity.TripAdapter.MyViewHolder(LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.list_item_ongoing_ride, parent, false));
        }





        @SuppressLint("SetTextI18n")
        @Override
        public void onBindViewHolder(@NonNull OngoingRideDetailActivity.TripAdapter.MyViewHolder holder, int position) {
            Datum datum = list.get(position);
            String picturePath=datum.getProvider().getAvatar();
            String imgPath=null;

            Glide.with(baseActivity())
                    .load(picturePath)
                    .apply(RequestOptions
                            .placeholderOf(R.drawable.ic_user_placeholder)
                            .dontAnimate()
                            .error(R.drawable.ic_user_placeholder).diskCacheStrategy(DiskCacheStrategy.ALL))
                    .into(holder.avatar);

            if(picturePath!=null) {
                if(picturePath.contains("public")) {
                    int indexOfPublic = picturePath.indexOf("public");
                    String beg = BuildConfig.BASE_IMAGE_URL;
                    String end = picturePath.substring(indexOfPublic);
                    imgPath = beg + end;
                    Glide.with(baseActivity())
                            .load(imgPath)
                            .apply(RequestOptions
                                    .placeholderOf(R.drawable.ic_user_placeholder)
                                    .dontAnimate()
                                    .error(R.drawable.ic_user_placeholder).diskCacheStrategy(DiskCacheStrategy.ALL))
                            .into(holder.avatar);
                }

            }
            holder.providerName.setText(datum.getProvider().getFirstName()+" "+datum.getProvider().getLastName());
            holder.phoneNo.setText(datum.getProvider().getMobile());
            holder.bookingId.setText(datum.getBookingId());
            holder.rideStatus.setText(datum.getStatus());
            holder.sourceAddress.setText(datum.getSAddress());
            holder.destinationAddress.setText(datum.getDAddress());
//            Glide.with(Objects.requireNonNull(getApplicationContext()))
//                    .load(datum.getStaticMap())
//                    .apply(RequestOptions
//                            .placeholderOf(R.drawable.gadi)
//                            .dontAnimate()
//                            .error(R.drawable.gadi).diskCacheStrategy(DiskCacheStrategy.ALL))
//                    .into(holder.staticMap);

            ServiceType mService = datum.getServiceType();
            holder.serviceType.setText(mService.getName().getEn());
//            if (mService != null) {
//                Glide.with(baseActivity())
//                        .load(BuildConfig.BASE_IMAGE_URL+mService.getImage())
//                        .apply(RequestOptions
//                                .placeholderOf(R.drawable.ic_car)
//                                .dontAnimate()
//                                .error(R.drawable.ic_car).diskCacheStrategy(DiskCacheStrategy.ALL))
//                        .into(holder.avatar);
//            }
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
            private CardView itemView;
            private TextView providerName,phoneNo,bookingId,rideStatus, serviceType,sourceAddress,destinationAddress;
            private ImageView staticMap, avatar;

            MyViewHolder(View view) {
                super(view);
                providerName=view.findViewById(R.id.provider_name);
                itemView = view.findViewById(R.id.item_view);
                phoneNo=view.findViewById(R.id.phone_no);
                bookingId = view.findViewById(R.id.booking_id);
                rideStatus=view.findViewById(R.id.ride_status);
                serviceType = view.findViewById(R.id.serviceType);
                sourceAddress=view.findViewById(R.id.source_address);
                destinationAddress=view.findViewById(R.id.destination_address);
                staticMap = view.findViewById(R.id.static_map);
                avatar = view.findViewById(R.id.avatar);
                itemView.setOnClickListener(this);
            }

            @Override
            public void onClick(View v) {

            }
        }
    }


}
