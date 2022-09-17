package com.movinggoods.app.ui.activity.register;

import static com.movinggoods.app.BuildConfig.BASE_URL;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatSpinner;

import com.chaos.view.PinView;
import com.facebook.accountkit.Account;
import com.facebook.accountkit.AccountKit;
import com.facebook.accountkit.AccountKitCallback;
import com.facebook.accountkit.AccountKitError;
import com.facebook.accountkit.PhoneNumber;
import com.google.firebase.iid.FirebaseInstanceId;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.PhoneOtpResponse;
import com.movinggoods.app.data.network.model.RegisterResponse;
import com.movinggoods.app.data.network.model.SettingsResponse;
import com.movinggoods.app.ui.activity.login.EmailActivity;
import com.movinggoods.app.ui.activity.main.MainActivity;
import com.movinggoods.app.ui.countrypicker.Country;
import com.movinggoods.app.ui.countrypicker.CountryPicker;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import es.dmoral.toasty.Toasty;

import static com.movinggoods.app.BuildConfig.BASE_URL;
import static java.security.AccessController.getContext;

public class RegisterActivity extends BaseActivity implements RegisterIView {

    @BindView(R.id.email)
    EditText email;
    @BindView(R.id.firm_name)
    EditText firmName;
    @BindView(R.id.firm_address)
    EditText firmAddress;
    @BindView(R.id.first_name)
    EditText firstName;
    @BindView(R.id.last_name)
    EditText lastName;
    @BindView(R.id.password)
    EditText password;
    @BindView(R.id.password_confirmation)
    EditText passwordConfirmation;
    @BindView(R.id.chkTerms)
    CheckBox chkTerms;
    @BindView(R.id.countryImage)
    ImageView countryImage;
    @BindView(R.id.countryNumber)
    TextView countryNumber;
    @BindView(R.id.phoneNumber)
    EditText phoneNumber;
    @BindView(R.id.lnrReferralCode)
    LinearLayout lnrReferralCode;
    @BindView(R.id.txtReferralCode)
    EditText txtReferalCode;
    @BindView(R.id.sexy_spinner)
    AppCompatSpinner sexy_Spinner;
    @BindView(R.id.radioButton)
    RadioGroup radioButton;
    @BindView(R.id.User)
    RadioButton User;
    @BindView(R.id.Enterprise_user)
    RadioButton Enterprise_user;
    @BindView(R.id.Bob)
    TextView Bob;
    DatePickerDialog picker;

    String GroupPostion="";
    private String countryDialCode = "+91";
    private CountryPicker mCountryPicker;
    private android.app.AlertDialog otpDialog;
    static boolean result = false;
    long leaveontime;
    int index=0;
    private int days;
    private int months;
    private int years;
    private int max_age;
    private int min_age;

    private RegisterPresenter<RegisterActivity> registerPresenter = new RegisterPresenter();
    private boolean isEmailAvailable = true;

    @Override
    public int getLayoutId() {
        return R.layout.activity_register;
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        registerPresenter.attachView(this);
        // Activity title will be updated after the locale has changed in Runtime
        setTitle(getString(R.string.register));
        lnrReferralCode.setVisibility(View.GONE);
        registerPresenter.getSettings();


        clickFunctions();

        setCountryList();

        TextView termsLink = findViewById(R.id.tv_terms_link);
        termsLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String link = BASE_URL;
                Intent myIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(link));
                startActivity(myIntent);
            }
        });


        Bob.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar cldr = Calendar.getInstance();
                int currentDay = cldr.get(Calendar.DAY_OF_MONTH);
                int currentMonth = cldr.get(Calendar.MONTH);
                int currentYear = cldr.get(Calendar.YEAR);
                 max_age=60;
                 min_age=18;
                // date picker dialog
                picker = new DatePickerDialog(RegisterActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                Bob.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);

/**         Changed by- Ashish on 08-06-2022
 *          Reason- performed the age calculation here.
 */
                                 days=currentDay-dayOfMonth;
                                 months=currentMonth-dayOfMonth;
                                 years=currentYear-year;
                                if(!(days>=0)){
                                    months--;
                                    if(!(months>=0)) {
                                        years--;
                                    }
                                }

                                if(years<0){
                                    years=0;
                                }
/**
 *          Code changes completed here.
 */
                            }
                        }, currentYear, currentMonth, currentDay);
                picker.getDatePicker().setMaxDate(System.currentTimeMillis());
                picker.show();

               /* Start_Date.setVisibility(View.VISIBLE);
                Text_DAte.setVisibility(View.GONE);
*/


            }
        });


        radioButton = (RadioGroup) findViewById(R.id.radioButton);


        radioButton.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                LinearLayout mainLayout = (LinearLayout) findViewById(R.id.vivek);
                LinearLayout mainLayout2 = (LinearLayout) findViewById(R.id.vivek2);
                View radioButton = radioGroup.findViewById(i);
                index = radioGroup.indexOfChild(radioButton);
                if (index == 1) {
                    mainLayout.setVisibility(View.VISIBLE);
                    mainLayout2.setVisibility(View.VISIBLE);
                } else {
                    mainLayout.setVisibility(View.GONE);
                    mainLayout2.setVisibility(View.GONE);
                }
                //Toast.makeText(RegisterActivity.this, ""+index, Toast.LENGTH_SHORT).show();
                GroupPostion = ""+index;
            }
        });


//        if (BuildConfig.DEBUG) {
//            email.setText("passageiro@gmail.com");
//            firstName.setText("Passageiro");
//            lastName.setText("Silva");
//            phoneNumber.setText("73999028532");
//            password.setText("123456");
//            passwordConfirmation.setText("123456");
//        }
    }

    private void setupSpinnerCities() {

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getApplicationContext(),
                R.array.gender_list, R.layout.spinner);
        adapter.setDropDownViewResource(R.layout.spinner);
        sexy_Spinner.setAdapter(adapter);
    }

    private void setCountryList() {
        mCountryPicker = CountryPicker.newInstance("Select Country");
        List<Country> countryList = Country.getAllCountries();
        Collections.sort(countryList, (s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));
        mCountryPicker.setCountriesList(countryList);

        setListener();
    }

    /* if (mobile_et.getText().toString().length() < 10) {
           Toast.makeText(LoginActivity.this, "Please Enter Valid Number", Toast.LENGTH_SHORT).show();
       } else {
           LoginAPI();
       }*/
    private void setListener() {
        mCountryPicker.setListener((name, code, dialCode, flagDrawableResID) -> {
            countryNumber.setText(dialCode);
            countryDialCode = dialCode;
            countryImage.setImageResource(flagDrawableResID);
            mCountryPicker.dismiss();
        });

        countryImage.setOnClickListener(v -> mCountryPicker.show(getSupportFragmentManager(), "COUNTRY_PICKER"));

        countryNumber.setOnClickListener(v -> mCountryPicker.show(getSupportFragmentManager(), "COUNTRY_PICKER"));

        getUserCountryInfo();
    }

    private void getUserCountryInfo() {
        Country country = getDeviceCountry(RegisterActivity.this);
        countryImage.setImageResource(country.getFlag());
        countryNumber.setText(country.getDialCode());
        countryDialCode = country.getDialCode();
    }

    private void clickFunctions() {
//        email.setOnFocusChangeListener((v, hasFocus) -> {
//            isEmailAvailable = true;
//            if (!hasFocus && !TextUtils.isEmpty(email.getText().toString()))
//                if (Patterns.EMAIL_ADDRESS.matcher(email.getText().toString()).matches())
//                    registerPresenter.verifyEmail(email.getText().toString().trim());
//        });

        phoneNumber.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus && !TextUtils.isEmpty(phoneNumber.getText().toString()))
                registerPresenter.verifyCredentials(phoneNumber.getText().toString(), countryDialCode);
        });
    }

    Calendar leaveontimecalnder;

    @OnClick({R.id.next, R.id.lblTerms, R.id.Bob})
    public void onViewClicked(View view) {
        switch (view.getId()) {

            case R.id.Bob:

                DatePickerDialog datePickerDialog = new DatePickerDialog(this, R.style.AlertDialogCustom, (view1, year, monthOfYear, dayOfMonth) -> {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, monthOfYear);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    calendar.set(Calendar.HOUR_OF_DAY, 0);
                    calendar.set(Calendar.MINUTE, 0);
                    calendar.set(Calendar.SECOND, 0);
                    calendar.set(Calendar.MILLISECOND, 0);

                    leaveontimecalnder = calendar;

                    leaveontime = calendar.getTimeInMillis();
                    Bob.setText(SIMPLE_DATE_FORMAT.format(calendar.getTime()));
                    Log.d("pk55", "Yearssss" + Calendar.getInstance().get(Calendar.YEAR));
                    Log.d("Yearssss", "pk55" + Calendar.YEAR);
                }, Calendar.getInstance().get(Calendar.YEAR), Calendar.getInstance().get(Calendar.MONTH), Calendar.getInstance().get(Calendar.DAY_OF_MONTH));


                Log.d("pk", "Yearssss" + Calendar.getInstance().get(Calendar.YEAR));


                datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
                datePickerDialog.show();


                break;

            case R.id.next:
                if (validate()) {
                    Country mCountry = getDeviceCountry(this);
                    //fbOtpVerify(mCountry.getCode(), mCountry.getDialCode(), phoneNumber.getText().toString());
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("mobile", phoneNumber.getText().toString());

                    if (phoneNumber.getText().toString().length() < 10) {
                        Toast.makeText(RegisterActivity.this, "Please enter valid Mobile Number.", Toast.LENGTH_SHORT).show();
                    } else {
                        register();
                    }

                    //registerPresenter.otp(map);
                }
                break;
            case R.id.lblTerms:
                showTermsConditionsDialog();
                break;
        }
    }

    private void showTermsConditionsDialog() {
        /**
         * Added by Ashish on 16-06-2022
         * Reason- Code to show loading animation.
         */
        showLoading();
        /**
         * End of code addition
         */
        AlertDialog.Builder alert = new AlertDialog.Builder(this,R.style.AlertDialogCustom);
        alert.setTitle(getText(R.string.terms_and_conditions));

        WebView wv = new WebView(this);
        wv.loadUrl(BuildConfig.TERMS_CONDITIONS);
        wv.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            /**
             * Added by- Ashish on 16-03-2022
             * Reason- Code to show loading animation until the terms and conditions are loaded.
             * @param view
             * @param url
             */

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                hideLoading();
                alert.setView(wv);
                alert.setNegativeButton("Close", (dialog, id) -> dialog.dismiss());
                alert.show();
            }
        });
         /**
         * End of Code addition
         */
/**
 * commented by- Ashish on 16-06-2022
 * Reason- Will show loading animation until the page has been sucessfully loaded.
 */
//        alert.setView(wv);
//        alert.setNegativeButton("Close", (dialog, id) -> dialog.dismiss());
//        alert.show();
        /**
         * End of comment
         */
    }

    private void register() {

        String password1 = password.getText().toString();

        /**
         * Commented by Manisha Date-10/09/2022
         */
//        if (TextUtils.isEmpty(password1) || password.getText().toString().length() < 8)
        //End of comment

        /**
         * Modified by Manisha Date-15/09/2022
         * Reason-To set password length min-5
         */
            if (TextUtils.isEmpty(password1) || password.getText().toString().length() < 5)
         //End of added code
        {
            password.setError(getString(R.string.invalid_password));
            password.requestFocus();
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("first_name", firstName.getText().toString());
        map.put("last_name", lastName.getText().toString());
        map.put("email", email.getText().toString());
        map.put("password", password.getText().toString());
        /**
         * Uncommented by- Ashish Dewangan
         * Reason- Only male(default) was being sent. since the below line was commented and was not being used.
         */
        map.put("gender", sexy_Spinner.getSelectedItem().toString());
        /**
         * Completion of uncomment.
         */
        map.put("referral_code", txtReferalCode.getText().toString());
        map.put("device_token", SharedHelper.getKey(this, "device_token"));
        map.put("device_id", SharedHelper.getKey(this, "device_id"));
        map.put("mobile", phoneNumber.getText().toString());
        map.put("country_code", countryNumber.getText().toString());
//        map.put("countryCode", SharedHelper.getKey(this, "countryCode"));
        map.put("device_type", BuildConfig.DEVICE_TYPE);
        map.put("login_by", "manual");
        //commented by ashish
        //map.put("role", GroupPostion.toString());
        map.put("role", ""+index);
        map.put("dob", Bob.getText().toString());
        map.put("firm_name", firmName.getText().toString());
        map.put("firm_address", firmAddress.getText().toString());
        showLoading();
        registerPresenter.register(map);
    }

    private boolean validate() {
        if(firstName.getText()!=null || firstName.getText().toString().equals("")){
            firstName.setText(firstName.getText().toString().trim());
        }
        if(lastName.getText()!=null || lastName.getText().toString().equals("")){
            lastName.setText(lastName.getText().toString().trim());
        }
        //password.requestFocus();
        if (email.getText().toString().isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email.getText().toString()).matches()) {
            email.setError(getString(R.string.invalid_email));
            email.requestFocus();
            return false;
        } else if (firstName.getText().toString().trim().isEmpty()) {
            firstName.setError(getString(R.string.invalid_first_name));
            firstName.requestFocus();
            return false;
        }
        /**
         * Added by- Ashish on 15-06-2022
         * Reason- Validation to check only alphanumeric should be taken as first name.
         */

        else if(!firstName.getText().toString().trim().matches( "^[a-zA-Z0-9]+$" )){
            firstName.setError(getString(R.string.invalid_first_name_structure1));
            firstName.requestFocus();
            return false;

        }else  if(!firstName.getText().toString().trim().matches( ".*[a-zA-Z]+.*" )){
            firstName.setError(getString(R.string.invalid_first_name_structure2));
            firstName.requestFocus();
            return false;
        }
        /**
         * Completion of added code
         */
        else if (lastName.getText().toString().trim().isEmpty()) {
            lastName.setError(getString(R.string.invalid_last_name));
            lastName.requestFocus();
            return false;
        }
        /**
         * Added by- Ashish on 15-06-2022
         * Reason- Validation to check only alphanumeric should be taken as last name.
         */
        else if(!lastName.getText().toString().trim().matches( "^[a-zA-Z0-9]+$" )){
            lastName.setError(getString(R.string.invalid_last_name_structure1));
            lastName.requestFocus();
            return false;
        }
        else  if(!lastName.getText().toString().trim().matches( ".*[a-zA-Z]+.*" )){
            lastName.setError(getString(R.string.invalid_last_name_structure2));
            lastName.requestFocus();
            return false;
        }
        /**
         * Completion of added code
         */
        else if (Bob.getText().toString().isEmpty() ) {
            Bob.setError("Please select date of birth");
            Bob.requestFocus();

          Toasty.error(this, "Please select date of birth", Toast.LENGTH_SHORT).show();
            return false;
        }
        /** Added by- Ashish on 08-06-2022
         *  Reason- validation to check the age of customer that should be more than 18 years.
         */

        else if(years<min_age){
            Bob.setError("Age can not be less than 18 years");
            Bob.requestFocus();
            Toasty.error(this, "Age can not be less than 18 years", Toast.LENGTH_SHORT).show();
            return false;
        }
        /**
         * Completion of added code
         */
        else if (phoneNumber.getText().toString().trim().isEmpty()) {
            phoneNumber.setError(getString(R.string.invalid_phone_number));
            phoneNumber.requestFocus();
            return false;
        }
        /**
         * Added by-Ashish on 15-06-2022
         * Reason- Phone no length validation implemented.
         */
        else if (phoneNumber.getText().toString().length()<10) {
            phoneNumber.setError(getString(R.string.valid_phone_number_length));
            phoneNumber.requestFocus();
            return false;
        }
        else if(!phoneNumber.getText().toString().matches( "^[0-9]+$" )){
            phoneNumber.setError("Only numeric digits are allowed on phone number");
            phoneNumber.requestFocus();
            return false;
        }
        /**
         * Completion of added code
         */
        else if (password.getText().toString().isEmpty()) {
            password.setError(getString(R.string.invalid_password));
            password.requestFocus();
            return false;
        }
  /**
  * Commented by Manisha Date-10/09/2022
  * Reason - To remove validation from Password text field
  */
//        else if ((password.getText().toString().length() < 8) || (password.getText().toString().length() > 12)) {
//            password.setError(getString(R.string.invalid_password_length));
//            password.requestFocus();
//            return false;
//        }

        /**
         * Added by Manisha Date-15/09/2022
         * Reason - To set password length min-5 max-15
         */
        else if ((password.getText().toString().length() < 5) || (password.getText().toString().length() > 15)) {
            password.setError(getString(R.string.invalid_password_length));
            password.requestFocus();
            return false;
        }
        /**
         * End of added code
         */

        /**
         * Added by- Ashish on 18-06-2022
         * Reason- Code that asks user to write combination of lettters,numbers, small caps,caps and special symbol
         */
//        else if (!password.getText().toString().matches( "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$"  )) {
//            password.setError(getString(R.string.invalid_password_structure));
//            password.requestFocus();
//            return false;
//        }
        /**
         * End of code addition
         */
/**
 * End of Comment by Manisha
 */

        else if (passwordConfirmation.getText().toString().isEmpty()) {

            passwordConfirmation.setError(getString(R.string.invalid_confirm_password));
            passwordConfirmation.requestFocus();
            return false;
        }/*else if (txtReferalCode.getText().toString().isEmpty()) {
            txtReferalCode.setError(" Please enter a valid Referral code");
            txtReferalCode.requestFocus();
            return false;
        } */else if (!password.getText().toString().equals(passwordConfirmation.getText().toString())) {
            /**
             * Commented by-Ashish 18-06-2022
             * Reason- it makes toast message rather than popup message below respected input box
             */
//            Toasty.error(this, getString(R.string.password_should_be_same), Toast.LENGTH_SHORT, true).show();
            /**
             * end of comment.
             */
            passwordConfirmation.setError(getString(R.string.password_should_be_same));
            passwordConfirmation.requestFocus();

            return false;
        }

            //   Toasty.success(this,  getString(R.string.password_should_be_same), Toast.LENGTH_SHORT).show();

        else if (radioButton.isSelected())
        {
            Toasty.error(this, "Please selected Option", Toast.LENGTH_SHORT, true).show();

            return false;
        }
        else if (SharedHelper.getKey(this, "device_token").isEmpty()) {
            FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(task -> {
                if (!task.isSuccessful()) {
                    Log.w("RegisterActivity", "getInstanceId failed", task.getException());
                    return;
                }
                Log.d("FCM_TOKEN", task.getResult().getToken());
                SharedHelper.putKey(RegisterActivity.this, "device_token", task.getResult().getToken());
            });
            return false;
        } else if (SharedHelper.getKey(this, "device_id").isEmpty()) {
            String deviceId = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
            SharedHelper.putKey(this, "device_id", deviceId);
            Toast.makeText(this, getString(R.string.invalid_device_id), Toast.LENGTH_SHORT).show();
            return false;
        } else if (!chkTerms.isChecked()) {
            Toasty.error(this, getString(R.string.please_accept_terms_condition), Toast.LENGTH_SHORT).show();
            return false;
        }
        /*
         Added by Manisha Sahu
         Date - 03/08/2022
         Reason - To check whether FirmName and FirmAddress Fields are filled or not
         */
        else if (Enterprise_user.isChecked())
        {
            if (firmName.getText().toString().isEmpty()) {
                firmName.setError(getString(R.string.invalid_firm_name));
                firmName.requestFocus();
                return false;
            }else if (firmAddress.getText().toString().isEmpty()) {
                firmAddress.setError(getString(R.string.invalid_firm_address));
                firmAddress.requestFocus();
                return false;
            }else {
                return true;
            }
        }
        /*
            End of Added code*/

//        else if (isEmailAvailable) {
//            if (BuildConfig.DEBUG) {
////                password.setText(null);
////                passwordConfirmation.setText(null);
//            }
//            showErrorMessage(email, getString(R.string.email_already_exist));
//
//            return false;
//        }
        else return true;
    }

    @Override
    public void onSuccess(RegisterResponse registerResponse) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        //Toast.makeText(this, response.getMessage(), Toast.LENGTH_SHORT).show();

        Toasty.success(this, getString(R.string.you_have_been_successfully_registered), Toast.LENGTH_SHORT).show();
       // Toast.makeText(this, getString(R.string.you_have_been_successfully_registered), Toast.LENGTH_SHORT).show();
        SharedHelper.putKey(this, "access_token", "Bearer " + registerResponse.getAccessToken());
        SharedHelper.putKey(this, "logged_in", true);
        finishAffinity();
        startActivity(new Intent(this, MainActivity.class));


    }

    @Override
    public void onOtpSuccess(PhoneOtpResponse object) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.otp_dialog, null);

        Button submitBtn = view.findViewById(R.id.submit_btn);
        final PinView pinView = view.findViewById(R.id.pinView);

        builder.setView(view);
        otpDialog = builder.create();
        otpDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        Toasty.success(this, object.getMessage(), Toast.LENGTH_SHORT).show();
        if (BuildConfig.DEBUG) {
            Toasty.success(this, "the OTP is " + object.getOtp(), Toast.LENGTH_LONG).show();
        }
        submitBtn.setOnClickListener(view1 -> {

            if (object.getOtp().equalsIgnoreCase(pinView.getText().toString())) {
                try {
                    Toasty.success(this, this.getResources().getString(R.string.otp_verified), Toast.LENGTH_SHORT).show();
                    register();
                    otpDialog.dismiss();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else try {
                Toasty.error(this, this.getResources().getString(R.string.otp_wrong), Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        });
        otpDialog.show();
    }

    @Override
    public void onSuccess(Object object) {

        isEmailAvailable = false;
    }

    @Override
    public void onSuccessPhoneNumber(Object object) {
    }

    @Override
    public void onVerifyPhoneNumberError(Throwable e) {

        String p = phoneNumber.getText().toString();
        if (p.equals(null)) {
            showErrorMessage(phoneNumber, getString(R.string.phone_number_already_exists));

        }
    }


    @Override
    public void onError(Throwable e) {
        hideLoading();
        // Toasty.success(this,e.getMessage(),Toast.LENGTH_LONG).show();
        Log.d("erreerrrrr", e.getMessage());

        handleError(e);
//Commented by Ashish        
//        Toasty.error(this,e.getMessage(),Toast.LENGTH_LONG).show();
//        Log.d("erreerrrrr",e.getMessage());
//
//        String l=txtReferalCode.getText().toString();
//        if (l.equals(null))
//        {
//             hideLoading();
//             showErrorMessage(txtReferalCode, "Please enter referral code");
//             handleError(e);
//        }
//        else {
//              hideLoading();
//              //Toasty.error(this,"Invalid Referral Code",Toast.LENGTH_SHORT).show();
//}
//        String p= phoneNumber.getText().toString();
//        if (p.equals(null))
//        {
//            showErrorMessage(phoneNumber, getString(R.string.phone_number_already_exists));
//            handleError(e);
//        }





    }

    @Override
    public void onVerifyEmailError(Throwable e) {
        isEmailAvailable = true;
        showErrorMessage(email, getString(R.string.email_already_exist));
    }

    private void showErrorMessage(EditText view, String message) {
        Toasty.error(this, message, Toast.LENGTH_SHORT).show();
        Toast.makeText(RegisterActivity.this, "" + message, Toast.LENGTH_SHORT).show();
        view.requestFocus();
        view.setText(null);
    }

    @Override
    protected void onActivityResult(final int requestCode, final int resultCode, final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ACCOUNT_KIT && data != null && resultCode == RESULT_OK) {
            AccountKit.getCurrentAccount(new AccountKitCallback<Account>() {
                @Override
                public void onSuccess(Account account) {
                    Log.d("AccountKit", "onSuccess: Account Kit" + AccountKit.getCurrentAccessToken().getToken());
                    if (AccountKit.getCurrentAccessToken().getToken() != null) {
                        PhoneNumber phoneNumber = account.getPhoneNumber();
                        SharedHelper.putKey(RegisterActivity.this, "countryCode", "+" + phoneNumber.getCountryCode());
                        SharedHelper.putKey(RegisterActivity.this, "mobile", phoneNumber.getPhoneNumber());
                        register();
                    }
                }

                @Override
                public void onError(AccountKitError accountKitError) {
                    Log.e("AccountKit", "onError: Account Kit" + accountKitError);
                }
            });
        }
    }

    @Override
    protected void onDestroy() {
        registerPresenter.onDetach();
        super.onDestroy();
    }

    @Override
    public void onSuccess(SettingsResponse response) {

        // Toast.makeText(RegisterActivity.this, ""+response.getReferral(), Toast.LENGTH_SHORT).show();

        //lnrReferralCode.setVisibility(response.getReferral().getReferral().equalsIgnoreCase("1") ? View.VISIBLE : View.GONE);

    }


}
