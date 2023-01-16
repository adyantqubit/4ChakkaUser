package com.movinggoods.app.ui.activity.wallet;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.cashfree.pg.api.CFPaymentGatewayService;
import com.cashfree.pg.core.api.CFSession;
import com.cashfree.pg.core.api.CFTheme;
import com.cashfree.pg.core.api.callback.CFCheckoutResponseCallback;
import com.cashfree.pg.core.api.utils.CFErrorResponse;
import com.cashfree.pg.ui.api.CFDropCheckoutPayment;
import com.cashfree.pg.ui.api.CFPaymentComponent;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.movinggoods.app.data.network.model.Wallet;
import com.movinggoods.app.data.network.model.WalletResponse;
import com.razorpay.Checkout;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.common.Constants;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.AddWallet;
import com.movinggoods.app.data.network.model.User;
import com.movinggoods.app.ui.activity.payment.PaymentActivity;

import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import es.dmoral.toasty.Toasty;

import static com.movinggoods.app.MvpApplication.isBraintree;
import static com.movinggoods.app.MvpApplication.isCard;
import static com.movinggoods.app.MvpApplication.isPaytm;
import static com.movinggoods.app.MvpApplication.isPayumoney;
import static com.movinggoods.app.data.SharedHelper.getKey;
import static com.movinggoods.app.ui.activity.payment.PaymentActivity.PICK_PAYMENT_METHOD;

/**
 * Added by Ashish on 25-09-2022
 * Issue No - Chakka-92
 * Reason - Payment gateway integration
 */
//public class WalletActivity extends BaseActivity implements WalletIView {
public class WalletActivity extends BaseActivity implements WalletIView, CFCheckoutResponseCallback {
    /**
     * End of code addition
     */

    private static final String TAG = "WalletActivity";
    @BindView(R.id.wallet_balance)
    TextView walletBalance;
    @BindView(R.id.amount)
    EditText amount;
    @BindView(R.id._199)
    Button _199;
    @BindView(R.id._599)
    Button _599;
    @BindView(R.id._1099)
    Button _1099;
    @BindView(R.id.add_amount)
    Button addAmount;
    @BindView(R.id.btnTransfetMoney)
    Button btntransferMoney;
    @BindView(R.id.cvAddMoneyContainer)
    CardView cvAddMoneyContainer;


    //Added by Manisha Date-31/08/2022
//    private WalletPresenter mPresenter = new WalletPresenter();
//    private double walletAmt;
//    @BindView(R.id.wallet_balance)
//    TextView tvWalletAmt;
    private double walletAmt;
    @BindView(R.id.rvWalletData)
    RecyclerView rvWalletData;
     @BindView(R.id.llWalletHistory)
     LinearLayout llWalletHistory;
     @BindView(R.id.tvWalletPlaceholder)
    TextView tvWalletPlaceholder;
    //End of Added code

    String regexNumber = "^(\\d{0,9}\\.\\d{1,4}|\\d{1,9})$";
    private WalletPresenter<WalletActivity> presenter = new WalletPresenter<>();
    private List<Wallet> walletList = new ArrayList<>();

    private static final int BRAINTREE_PAYMENT_REQUEST_CODE = 101;

    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */
    CFSession.Environment cfEnvironment = CFSession.Environment.SANDBOX;
    /**
     * End of code addition
     */

    @Override
    public int getLayoutId() {
        return R.layout.activity_wallet;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void initView() {

        ButterKnife.bind(this);
        presenter.attachView(this);
        // Activity title will be updated after the locale has changed in Runtime
        setTitle(getString(R.string.wallet));

        /**
         * Added by Ashish on 25-09-2022
         * Issue No - Chakka-92
         * Reason - Payment gateway integration
         */
        try {
            CFPaymentGatewayService.getInstance().setCheckoutCallback(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
        /**
         * End of code addition
         */

        _199.setText(SharedHelper.getKey(this, "currency") + " " + getString(R.string._199));
        _599.setText(SharedHelper.getKey(this, "currency") + " " + getString(R.string._599));
        _1099.setText(SharedHelper.getKey(this, "currency") + " " + getString(R.string._1099));
        amount.setTag(SharedHelper.getKey(this, "currency"));
        Double d = Double.parseDouble(SharedHelper.getKey(this, "walletBalance", "0"));
        int i = d.intValue();
        /**
         * Commented by- Ashish on 06-07-2022
         * Reason- it shows int value on wallet rather than decimal
         */
//        walletBalance.setText(SharedHelper.getKey(this, "currency") + " " +(i));
        /**
         * End of comment
         */

        //Added by Manisha Date-26/09/2022
        //walletBalance.setText(SharedHelper.getKey(this, "currency") + " " +(d));
        //end of comment

        /**
         * Added by Manisha Date-26/09/2022
         * Reason - show loading page untill wallet amount updated
         */
        showLoading();
        /**
         * End of added code
         */


        presenter.wallet();

        Log.d("useeijfvnnbvje","::::::::"+i);

        if (!isCard && !isBraintree && !isPaytm && !isPayumoney && !BaseActivity.online ) {
            cvAddMoneyContainer.setVisibility(View.GONE);
            addAmount.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @OnClick({R.id._199, R.id._599, R.id._1099, R.id.add_amount, R.id.btnTransfetMoney})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id._199:
                amount.setText(getString(R.string._199));
                break;
            case R.id._599:
                amount.setText(getString(R.string._599));
                break;
            case R.id._1099:
                amount.setText(getString(R.string._1099));
                break;
            case R.id.add_amount:
                if (!amount.getText().toString().trim().matches(regexNumber)) {
                    Toasty.info(baseActivity(), getString(R.string.invalid_amount), Toast.LENGTH_SHORT).show();
                    return;
                }
                if(BaseActivity.online){
                    /**
                     * Commented by Ashish
                     */
//                    startPaymentRaz();
                    /**
                     * End of comment
                     */
                    /**
                     * Added by Ashish on 25-09-2022
                     * Issue No - Chakka-92
                     * Reason - Payment gateway integration
                     */

                    /**
                     * Commented by Ashish date-15/01/2023
                     * * Reason-To disable add amount feature on wallet
                     */
                    //startPaymentCashfree();
                    /**
                     * End of comment
                     */

                    /**
                     * Added by Ashish date-15/01/2023
                     * Reason-To disable add amount feature on wallet
                     */
                    Toasty.info(baseActivity(),"Coming soon...!!!!", Toast.LENGTH_LONG).show();

                    /**
                     * End of code addition
                     */
                }else{
                    Intent intent = new Intent(baseActivity(), PaymentActivity.class);
                    intent.putExtra("hideCash", true);
                    startActivityForResult(intent, PICK_PAYMENT_METHOD);
                }
                break;
            case R.id.btnTransfetMoney:
                startMoneyTransfer();
        }
    }


    public void onPaymentSuccess(String razorpayPaymentID) {
        try {
            Toast.makeText(this, "Payment Successful ", Toast.LENGTH_SHORT).show();
            addMoney2();
        } catch (Exception e) {
            Log.e(TAG, "Exception in onPaymentSuccess", e);
        }
    }

    private void addMoney2() {

        showLoading();
        presenter.addMoneyRaz(amount.getText().toString());
    }

    public void onPaymentError(int code, String response) {
        try {
            //Commented by Manisha Date-23/09/2022
            //Toast.makeText(this, "Payment failed: " + code + " " + response, Toast.LENGTH_SHORT).show();

            /**
             * Added by Manisha Date-23/09/2022
             * Issue - CHAKKA-87
             * Reason - when user cancel the payment then a message should be displayed 'payment cancelled'
             */
            Toast.makeText(this, " " + response, Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Log.e(TAG, "Exception in onPaymentError", e);
        }
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_PAYMENT_METHOD && resultCode == Activity.RESULT_OK && data != null)
            switch (data.getStringExtra("payment_mode")) {
                case Constants.PaymentMode.CARD:
                    HashMap<String, Object> map = new HashMap<>();
                    String cardId = data.getStringExtra("card_id");
                    map.put("amount", amount.getText().toString());
                    map.put("payment_mode", "CARD");
                    map.put("card_id", cardId);
                    map.put("user_type", "app");
                    showLoading();
                    presenter.addMoney(map);
                    break;
            }
    }

    public void startMoneyTransfer(){
//        RazorpayClient razorpay = new RazorpayClient("[YOUR_KEY_ID]", "[YOUR_KEY_SECRET]");
//
//        JSONObject transferRequest = new JSONObject();
//        transferRequest.put("amount",50000);
//        transferRequest.put("currency","INR");
//        transferRequest.put("account","acc_CPRsN1LkFccllA");
//
//        Transfer transfer = razorpay.transfers.create(transferRequest);
    }

    String name;
    String email;
    String phone;

    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */
    public void startPaymentCashfree() {
        presenter.createCashfreeOrder(amount.getText().toString());

    }

    @Override
    public void onCreateCashfreeOrderSuccess(JsonObject obj) {
        //start payment
        initiateCashfreePayment(obj);

    }

    private void initiateCashfreePayment(JsonObject obj) {
        JsonElement je=obj.get("order_id");
        String order_id=je.getAsString();
        je=obj.get("order_token");
        String order_token=je.getAsString();

        try {
            CFSession cfSession = new CFSession.CFSessionBuilder()
                    .setEnvironment(cfEnvironment)
                    .setOrderToken(order_token)
                    .setOrderId(order_id)
                    .build();
            CFPaymentComponent cfPaymentComponent = new CFPaymentComponent.CFPaymentComponentBuilder()
                    // Shows only Card and UPI modes
                    .add(CFPaymentComponent.CFPaymentModes.CARD)
                    .add(CFPaymentComponent.CFPaymentModes.UPI)
                    .build();
            // Replace with your application's theme colors
            CFTheme cfTheme = new CFTheme.CFThemeBuilder()
                    .setNavigationBarBackgroundColor("#fc2678")
                    .setNavigationBarTextColor("#ffffff")
                    .setButtonBackgroundColor("#fc2678")
                    .setButtonTextColor("#ffffff")
                    .setPrimaryTextColor("#000000")
                    .setSecondaryTextColor("#000000")
                    .build();
            CFDropCheckoutPayment cfDropCheckoutPayment = new CFDropCheckoutPayment.CFDropCheckoutPaymentBuilder()
                    .setSession(cfSession)
                    //.setCFUIPaymentModes(cfPaymentComponent)
                    .setCFNativeCheckoutUITheme(cfTheme)
                    .build();
            CFPaymentGatewayService gatewayService = CFPaymentGatewayService.getInstance();
            gatewayService.doPayment(WalletActivity.this, cfDropCheckoutPayment);
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    @Override
    public void onPaymentVerify(String s) {
        try {
            Toast.makeText(this, "Payment Successful ", Toast.LENGTH_LONG).show();
            addMoneyCashfree();
        } catch (Exception e) {
            Log.e(TAG, "Exception in onPaymentSuccess", e);
        }
    }

    @Override
    public void onPaymentFailure(CFErrorResponse cfErrorResponse, String s) {
        try {
            Toast.makeText(this, "Payment Failed ", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Log.e(TAG, "Exception in onPaymentError", e);
        }
    }

    private void addMoneyCashfree() {

        showLoading();
        presenter.addMoneyCashfree(amount.getText().toString());
    }

    /**
     * End of code addition
     */

    public void startPaymentRaz() {
        /*
          You need to pass current activity in order to let Razorpay create CheckoutActivity
         */
        final Activity activity = this;
        
        final Checkout co = new Checkout();

        try {
            JSONObject options = new JSONObject();

            User user = new Gson().fromJson(SharedHelper.getKey(this, "userInfo"), User.class);
            if (user != null) {
                name=user.getFirstName();
                email=user.getEmail();
                phone=user.getMobile();
            }

            options.put("name", name);
            options.put("description", "Wallet ReCharges");
            //You can omit the image option to fetch the image from dashboard
            //options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png");
            options.put("currency", "INR");
            options.put("amount", Double.parseDouble(amount.getText().toString())*100);

            JSONObject preFill = new JSONObject();
            preFill.put("email", email);
            preFill.put("contact",phone);

            options.put("prefill", preFill);

            co.open(activity, options);
        } catch (Exception e) {
            Toast.makeText(activity, "Error in payment: " + e.getMessage(), Toast.LENGTH_SHORT)
                    .show();
            e.printStackTrace();
        }
    }

    @Override
    public void successs(AddWallet object) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        if(object.getMessage().equals("Transaction Failed")){
            Toast.makeText(this, "\n" +
                    "Card failed or insufficient balance! Please try again.", Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this, object.getMessage(), Toast.LENGTH_LONG).show();
        }

        amount.setText("");

        SharedHelper.putKey(this, "walletBalance", String.valueOf(object.getBalance()));
        walletBalance.setText(getKey(this, "currency") + " " +(Double.parseDouble(String.valueOf(object.getBalance()))));


    }

    @Override
    public void onSuccess(AddWallet wallet) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        if(wallet.getMessage().equals("Transaction Failed")){
            Toast.makeText(this, "\n" +
                    "Card failed or insufficient balance! Please try again.", Toast.LENGTH_LONG).show();
        }else{
            Toast.makeText(this, wallet.getMessage(), Toast.LENGTH_LONG).show();
        }

        amount.setText("");

//        SharedHelper.putKey(this, "walletBalance", String.valueOf(wallet.getBalance()));
        Double d = Double.parseDouble(SharedHelper.getKey(this, "walletBalance", "0"));
//        int i = d.intValue();
        walletBalance.setText(SharedHelper.getKey(this, "currency") + " " + (d));
    }

    //Added by Manisha Date-31/08/2022
    @Override
    public void onSuccess(WalletResponse response) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        /**
         * Added by Manisha Date-26/09/2022
         * Issue - 73
         * Reason - wallet amount is not updated frequently .need go back and click on wallet again then its updated.
         */
        walletBalance.setText(SharedHelper.getKey(this, "currency") +" "+String.valueOf(response.getWalletBalance()));
        /**
         * End of added code
         */
        if (response.getWallets() != null && response.getWallets().size() > 0) {
            llWalletHistory.setVisibility(View.VISIBLE);
            tvWalletPlaceholder.setVisibility(View.GONE);
            walletList.clear();
            walletList.addAll(response.getWallets());
            rvWalletData.setLayoutManager(new LinearLayoutManager(this));
            rvWalletData.setAdapter(new MyListAdapter(walletList));

        }
         else {
            llWalletHistory.setVisibility(View.GONE);
            tvWalletPlaceholder.setVisibility(View.VISIBLE);
        }
    }


    //End of added code

    @Override
    public void onError(Throwable e) {
        handleError(e);
        Toast.makeText(getApplicationContext(), ""+e.getMessage(), Toast.LENGTH_SHORT).show();
    }


    public class MyListAdapter extends RecyclerView.Adapter<MyListAdapter.ViewHolder>{
        private List<Wallet> mWallet;

        // RecyclerView recyclerView;
        public MyListAdapter(List<Wallet> walletList) {
            this.mWallet = walletList;
        }
        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
            View listItem= layoutInflater.inflate(R.layout.list_item_wallet, parent, false);
            ViewHolder viewHolder = new ViewHolder(listItem);
            return viewHolder;
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
           holder.tvId.setText(""+mWallet.get(position).getTransactionAlias());
           holder.tvDateVal.setText(parseDateToddMMyyyy(mWallet.get(position).getCreatedAt().substring(0,10)+" "+mWallet.get(position).getCreatedAt().substring(12,19 )));
          if( mWallet.get(position).getType().equalsIgnoreCase("C")){
              holder.tvAmountVal.setTextColor(getResources().getColor(R.color.green));
              holder.tvAmountVal.setText(""+mWallet.get(position).getAmount());
              holder.tvMain.setOnClickListener(new View.OnClickListener() {

                  @Override
                  public void onClick(View view) {
                      //added by Manisha date-14/09/2022 Reason-To add toggle functionality in Transaction description
                      holder.tvTrans.setVisibility(holder.tvTrans.getVisibility()==View.VISIBLE?View.GONE:View.VISIBLE);
                      holder.tvdesc.setText(mWallet.get(position).getTransactionDesc());
                  }
              });

          }
          else{
              holder.tvAmountVal.setTextColor(getResources().getColor(R.color.quantum_googred));
              holder.tvAmountVal.setText(""+mWallet.get(position).getAmount());
              holder.tvMain.setOnClickListener(new View.OnClickListener() {
                  @Override
                  public void onClick(View view) {
                      //added by Manisha date-14/09/2022 Reason-To add toggle functionality in Transaction description
                      holder.tvTrans.setVisibility(holder.tvTrans.getVisibility()==View.VISIBLE?View.GONE:View.VISIBLE);
                      //End of added code
                      holder.tvdesc.setText(mWallet.get(position).getTransactionDesc());

                  }
              });

          }

        }


        @Override
        public int getItemCount() {
            return mWallet.size();
        }

        public String parseDateToddMMyyyy(String time) {
            String inputPattern = "yyyy-MM-dd HH:mm:ss";
            String outputPattern = "dd/MM/yyyy";
            SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
            SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);

            Date date = null;
            String str = null;

            try {
                date = inputFormat.parse(time);
                str = outputFormat.format(date);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            return str;
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            public TextView tvId, tvAmountVal, tvDateVal,tvdesc;
            public LinearLayout tvTrans,tvMain;

            public ViewHolder(View itemView) {
                super(itemView);
                tvId = itemView.findViewById(R.id.tvId);
                tvAmountVal = itemView.findViewById(R.id.tvAmt);
                tvDateVal = itemView.findViewById(R.id.tvDate);
                tvdesc=itemView.findViewById(R.id.tvDesc);
                tvMain=itemView.findViewById(R.id.tvMain);
                tvTrans=itemView.findViewById(R.id.tvTransDesc);
            }
        }
    }

    @Override
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }
}
