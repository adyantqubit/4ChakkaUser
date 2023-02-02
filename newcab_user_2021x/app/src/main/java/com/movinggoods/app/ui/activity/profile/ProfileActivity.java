package com.movinggoods.app.ui.activity.profile;

import android.Manifest;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatSpinner;

import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.movinggoods.app.BuildConfig;
import com.movinggoods.app.MvpApplication;
import com.movinggoods.app.R;
import com.movinggoods.app.base.BaseActivity;
import com.movinggoods.app.data.SharedHelper;
import com.movinggoods.app.data.network.model.User;
import com.movinggoods.app.ui.activity.WelcomeActivityNew;
import com.movinggoods.app.ui.activity.change_password.ChangePasswordActivity;
import com.movinggoods.app.ui.activity.main.MainActivity;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import de.hdodenhof.circleimageview.CircleImageView;
import es.dmoral.toasty.Toasty;
import id.zelory.compressor.Compressor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import pl.aprilapps.easyphotopicker.DefaultCallback;
import pl.aprilapps.easyphotopicker.EasyImage;

import static com.movinggoods.app.data.SharedHelper.key.PROFILE_IMG;

public class ProfileActivity extends BaseActivity implements ProfileIView {

    @BindView(R.id.picture)
    CircleImageView picture;
    @BindView(R.id.completeData)
    LinearLayout completeData;
    @BindView(R.id.first_name)
    EditText firstName;
    @BindView(R.id.last_name)
    EditText lastName;
    @BindView(R.id.mobile)
    //Commented by Ashish
    //@BindView(R.id.mobile)
    //TextView mobile;
    //Modified by Ashish
    EditText mobile;
    @BindView(R.id.email)
    EditText email;
    File imgFile = null;
    @BindView(R.id.save)
    Button save;
    @BindView(R.id.update)
    Button update;
    @BindView(R.id.change_password)
    TextView changePassword;
    @BindView(R.id.qr_scan)
    ImageView ivQrScan;
    @BindView(R.id.gender)
    TextView gender;

    private String dbMobile;

    public static final int REQUEST_PERMISSION = 100;
    private ProfilePresenter<ProfileActivity> profilePresenter = new ProfilePresenter<>();
    private String qrCodeUrl;
    private AlertDialog mDialog;
    private String userAvatar="";

    /**
     * Commented by Ashish Date-02/02/2023
     * Reason - When user signing up using google auth and then edit profile page opening and he was unable to add phone num and profile picture
     */
    public static boolean isRunning=false;
    /**
     * End of added code
     */

    @BindView(R.id.sexy_spinner_upd)
    AppCompatSpinner sexy_Spinner;
    @Override
    public int getLayoutId() {
        return R.layout.activity_profile;
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        profilePresenter.attachView(ProfileActivity.this);
        setTitle(getString(R.string.profile));
        //Added by Ashish
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        showLoading();
        profilePresenter.profile();
        Glide.with(baseActivity())
                .load(SharedHelper.getKey(baseActivity(), PROFILE_IMG))
                .apply(RequestOptions
                        .placeholderOf(R.drawable.ic_user_placeholder)
                        .dontAnimate()
                        .error(R.drawable.ic_user_placeholder))
                .into(picture);

        setupSpinnerCities();
    }
/**
* Added by Ashish
*/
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
    /**
    * End of code addition
    */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        EasyImage.handleActivityResult(requestCode, resultCode, data, ProfileActivity.this, new DefaultCallback() {
            @Override
            public void onImagesPicked(@NonNull List<File> imageFiles, EasyImage.ImageSource source, int type) {
                imgFile = imageFiles.get(0);
                Glide.with(baseActivity())
                        .load(Uri.fromFile(imgFile))
                        .apply(RequestOptions
                                .placeholderOf(R.drawable.ic_user_placeholder)
                                .dontAnimate()
                                .error(R.drawable.ic_user_placeholder))
                        .into(picture);
            }
        });
    }

    @Override
    public void onSuccessPhoneNumber(Object object) {
        updateDetails();
    }

    @Override
    public void onVerifyPhoneNumberError(Throwable e) {
        Toasty.error(this, getString(R.string.phone_number_already_exists), Toast.LENGTH_SHORT).show();
    }

    @OnClick({R.id.picture, R.id.save, R.id.change_password, R.id.qr_scan, R.id.update})
    public void onViewClicked(View view) {

        switch (view.getId()) {
            case R.id.picture:
                if (hasPermission(Manifest.permission.CAMERA) && hasPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE))
                    pickImage();
                else
                    requestPermissionsSafely(new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_PERMISSION);
                break;
            case R.id.save:
            //commented by Ashish
            //reason- update button will do this task
//                Toasty.success(this,"Profile Save Successfully").show();
//                onBackPressed ();
//                updateProfile();
                break;
            case R.id.update:
                updateProfile();
                /**
                 * Commented by-Ashish on 16-06-2022
                 * Reason- The below code launches new activity to edit profile which was an extra step.
                 * This can be done on current activity.
                 */
                //startActivity(new Intent(this, EditProfile.class));
                /**
                 * End of comment.
                 */
                break;

            case R.id.change_password:
                startActivity(new Intent(this, ChangePasswordActivity.class));
                break;
            case R.id.qr_scan:
                if (!TextUtils.isEmpty(qrCodeUrl)) showQRCodePopup();
                break;
        }
    }

    private void showQRCodePopup() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this,R.style.AlertDialogCustom);
        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_qrcode_image, null);

        ImageView qrImage = view.findViewById(R.id.qr_image);
        ImageView close = view.findViewById(R.id.ivClose);

        Glide.with(ProfileActivity.this)
                .load(qrCodeUrl)
                .apply(RequestOptions
                        .placeholderOf(R.drawable.ic_qr_code)
                        .dontAnimate().error(R.drawable.ic_qr_code))
                .into(qrImage);

        builder.setView(view);
        mDialog = builder.create();
        mDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        close.setOnClickListener(view1 -> mDialog.dismiss());

        mDialog.show();
    }

    private void updateProfile() {
        if(firstName.getText()!=null || firstName.getText().toString().equals("")){
            firstName.setText(firstName.getText().toString().trim());
        }
        if(lastName.getText()!=null || lastName.getText().toString().equals("")){
            lastName.setText(lastName.getText().toString().trim());
        }
        if (userAvatar == null && imgFile == null) {
            //Commented by Manisha Date-17/09/2022
//            Toast.makeText(this, "\n" + "Please submit your profile picture1", Toast.LENGTH_SHORT).show();

            /**
             * Added by Manisha Date-17/09/2022
             * Issue-4ch-15
             * need to remove 1 from message
             */
            Toast.makeText(this, "\n" + "Please submit your profile picture", Toast.LENGTH_SHORT).show();
        } 
        //commented by - ashish
        // reason- should not update email
        //else if (email.getText().toString().isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email.getText().toString()).matches()) {
        //    email.setError(getString(R.string.invalid_email));
        //    email.requestFocus();
           // Toast.makeText(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT).show();


        else if (firstName.getText().toString().isEmpty()) {
            firstName.setError(getString(R.string.invalid_first_name));
            firstName.requestFocus();
           // Toast.makeText(this, getString(R.string.invalid_first_name), Toast.LENGTH_SHORT).show();
        }
        /**
         * Added by- Ashish on 16-06-2022
         * Reason- Validation to check only alphanumeric should be taken as first name.
         */
        else if(!firstName.getText().toString().matches( "^[a-zA-Z0-9]+$" )){
            firstName.setError(getString(R.string.invalid_first_name_structure1));
            firstName.requestFocus();


        }else  if(!firstName.getText().toString().matches( ".*[a-zA-Z]+.*" )){
            firstName.setError(getString(R.string.invalid_first_name_structure2));
            firstName.requestFocus();

        }
        /**
         * Completion of added code
         */
        else if (lastName.getText().toString().isEmpty()) {
            lastName.setError(getString(R.string.invalid_last_name));
            lastName.requestFocus();
           // Toast.makeText(this, getString(R.string.invalid_last_name), Toast.LENGTH_SHORT).show();
        }
        /**
         * Added by- Ashish on 16-06-2022
         * Reason- Validation to check only alphanumeric should be taken as last name.
         */
        else if(!lastName.getText().toString().matches( "^[a-zA-Z0-9]+$" )){
            lastName.setError(getString(R.string.invalid_last_name_structure1));
            lastName.requestFocus();

        }
        else  if(!lastName.getText().toString().matches( ".*[a-zA-Z]+.*" )){
            lastName.setError(getString(R.string.invalid_last_name_structure2));
            lastName.requestFocus();

        }
        /**
         * Completion of added code
         */
        else if (mobile.getText().toString().isEmpty()) {
            mobile.setError(getString(R.string.invalid_mobile));
            mobile.requestFocus();
            //Toast.makeText(this, getString(R.string.invalid_mobile), Toast.LENGTH_SHORT).show();
        }
        /**
         * Added by-Ashish on 16-06-2022
         * Reason- Phone no length validation implemented.
         */
        else if (mobile.getText().toString().length()!=10) {
            mobile.setError(getString(R.string.valid_phone_number_length));
            mobile.requestFocus();

        }
        else if(!mobile.getText().toString().matches( "^[0-9]+$" )){
            mobile.setError("Only numeric digits are allowed on phone number");
            mobile.requestFocus();

        }
        /**
         * Completion of added code
         */
        else if (email.getText().toString().isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email.getText().toString()).matches()) {
            email.setError(getString(R.string.invalid_email));
            email.requestFocus();
           // Toast.makeText(this, getString(R.string.invalid_email), Toast.LENGTH_SHORT).show();
        }
        else updateDetails();
    }

    private void setupSpinnerCities(){

//        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getApplicationContext(),
//                R.array.gender_list, R.layout.spinner);
//        adapter.setDropDownViewResource(R.layout.spinner);
//        sexy_Spinner.setAdapter(adapter);
    }
    private void updateDetails() {
        HashMap<String, RequestBody> map = new HashMap<>();
        map.put("first_name", RequestBody.create(MediaType.parse("text/plain"), firstName.getText().toString()));
        map.put("last_name", RequestBody.create(MediaType.parse("text/plain"), lastName.getText().toString()));
        map.put("email", RequestBody.create(MediaType.parse("text/plain"), email.getText().toString()));
        map.put("mobile", RequestBody.create(MediaType.parse("text/plain"), mobile.getText().toString()));
        map.put("country_code", RequestBody.create(MediaType.parse("text/plain"), SharedHelper.getKey(ProfileActivity.this, "country_code")));
        map.put("gender",RequestBody.create(MediaType.parse("text/plain"),(sexy_Spinner.getSelectedItem().toString())));
        MultipartBody.Part filePart = null;
        if (imgFile != null)
            try {
                File compressedImageFile = new Compressor(this).compressToFile(imgFile);
                filePart = MultipartBody.Part.createFormData("picture", compressedImageFile.getName(),
                        RequestBody.create(MediaType.parse("image*//jpg"), compressedImageFile));
            } catch (IOException e) {
                e.printStackTrace();
            }
        showLoading();
        Log.d("whefnjbdsja",":::::"+filePart);
        profilePresenter.update(map, filePart);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case REQUEST_PERMISSION:
                if (grantResults.length > 0) {
                    boolean permission1 = grantResults[1] == PackageManager.PERMISSION_GRANTED;
                    boolean permission2 = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                    if (permission1 && permission2) pickImage();
                    else
                        Toast.makeText(getApplicationContext(), R.string.please_give_permissions, Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }

    @Override
    public void onSuccess(@NonNull User user) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }

        //Seta avatar
        userAvatar = user.getPicture();

        String loginBy = user.getLoginBy();
        SharedHelper.putKey(this, "lang", user.getLanguage());
        changePassword.setVisibility(loginBy.equalsIgnoreCase("facebook")
                || loginBy.equalsIgnoreCase("google") ? View.INVISIBLE : View.GONE);
        firstName.setText(user.getFirstName());
        lastName.setText(user.getLastName());
        mobile.setText(user.getMobile());
        /**
         * Added by- Ashish on 17-09-2022
         * Issue No- 4CH-31
         * Reason-  to logout user on profile page if phone number(profile) is not updated on back pressed
         */
        dbMobile=user.getMobile();
        /**
         * End of code addition
         */
        email.setText(user.getEmail());
        /**
         * Added by- Ashish on 08-0-2022
         * Reason- to show correct gender on profile
         */
        if(user.getGender().equalsIgnoreCase("male")){
            ArrayAdapter<CharSequence> ad = ArrayAdapter.createFromResource(getApplicationContext(),
                    R.array.gender_list1, R.layout.spinner);
            sexy_Spinner.setAdapter(ad);
        }else{
            ArrayAdapter<CharSequence> ad = ArrayAdapter.createFromResource(getApplicationContext(),
                    R.array.gender_list2, R.layout.spinner);
            sexy_Spinner.setAdapter(ad);
        }
        /**
         * End of code addition
         */
        gender.setText(user.getGender());
        SharedHelper.putKey(this, "stripe_publishable_key", user.getStripePublishableKey());
        SharedHelper.putKey(this, "measurementType", user.getMeasurement());
        Glide.with(baseActivity())
                .load(BuildConfig.BASE_IMAGE_URL + user.getPicture())
                .apply(RequestOptions
                        .placeholderOf(R.drawable.ic_user_placeholder)
                        .dontAnimate().error(R.drawable.ic_user_placeholder))
                .into(picture);

        Log.d("UserPicher",":::::::"+user.getPicture());


        MvpApplication.showOTP = user.getRide_otp().equals("1");

        qrCodeUrl = !TextUtils.isEmpty(user.getQrcode_url()) ? BuildConfig.BASE_URL + user.getQrcode_url() : null;
        ivQrScan.setVisibility(TextUtils.isEmpty(qrCodeUrl) ? View.GONE : View.GONE);
    }

    @Override
    public void onUpdateSuccess(User user) {
        try {
            hideLoading();
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        SharedHelper.putKey(this, "lang", user.getLanguage());
        SharedHelper.putKey(this, "stripe_publishable_key", user.getStripePublishableKey());
        SharedHelper.putKey(this, "measurementType", user.getMeasurement());
//        try {
//            MvpApplication.showOTP = user.getRide_otp().equals("2");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        //Commented by Manisha Date-17/09/2022
        //finish();
        //End of comment

        //Added by ashish
        Intent intent =new Intent(ProfileActivity.this, MainActivity.class);
        intent.putExtra("avatar", BuildConfig.BASE_IMAGE_URL + user.getPicture());
        userAvatar = BuildConfig.BASE_IMAGE_URL + user.getPicture();
        startActivity(intent);
        //end of code addition
        Toasty.success(this, getText(R.string.profile_updated), Toast.LENGTH_SHORT).show();
        /**Added by Manisha Date-17/09/2022
        *Issue - 4ch-25
        *Reason-  When user login via google oauth profile pic not shown on profile.*/
        finish();
        //End of Added code
    }

    @Override
    public void onError(Throwable e) {

        handleError(e);
    }

    @Override
    protected void onDestroy() {
        profilePresenter.onDetach();
        super.onDestroy();
    }

//    @Override
//    public void onBackPressed () {
//        if (getFragmentManager().getBackStackEntryCount() == 0) {
//            finish();
//            startActivity(new Intent(ProfileActivity.this, MainActivity.class));
//
//        } else {
//            getFragmentManager().popBackStack();
//        }
//    }

    @Override
    public void onBackPressed () {
        /**
         * Added by- Ashish on 17-09-2022
         * Issue No- 4CH-31
         * Reason-  to logout user on profile page if phone number(profile) is not updated on back pressed
         */
        if(dbMobile==null || dbMobile.isEmpty() ){
            ShowLogoutPopUp();
        }
        /**
         * End of code addition
         */
        else {
            /**
             * End of code addition
             */
            if (getFragmentManager().getBackStackEntryCount() == 0) {
                this.finish();
                /**
                 * Commented by Ashish Date-02/02/2023
                 * Reason - When user signing up using google auth and then edit profile page opening and he was unable to add phone num and profile picture
                 */
                isRunning=false;
                /**
                 * End of added code
                 */
            } else {

                getFragmentManager().popBackStack();
                /**
                 * Commented by Ashish Date-02/02/2023
                 * Reason - When user signing up using google auth and then edit profile page opening and he was unable to add phone num and profile picture
                 */
                isRunning=false;
                /**
                 * End of added code
                 */
            }
        }
    }
    /**
     * Added by- Ashish on 17-09-2022
     * Issue No- 4CH-31
     * Reason-  to logout user on profile page if phone number(profile) is not updated on back pressed
     */
    public void ShowLogoutPopUp() {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(ProfileActivity.this,R.style.AlertDialogCustom);
        alertDialogBuilder
                .setMessage(getString(R.string.are_sure_you_want_to_logout)).setCancelable(false)
                .setPositiveButton(getString(R.string.yes), (dialog, id) ->{ profilePresenter.logout(SharedHelper.getKey(this, "user_id"));
                    /**
                     * Commented by Ashish Date-02/02/2023
                     * Reason - When user signing up using google auth and then edit profile page opening and he was unable to add phone num and profile picture
                     */
                    isRunning=false;})
                    /**
                     * End of added code
                     */
                .setNegativeButton(getString(R.string.no), (dialog, id) -> dialog.cancel());
        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
    }

    @Override
    public void onSuccessLogout(Object object) {
        LogoutApp();
    }

    protected void LogoutApp() {
        SharedHelper.clearSharedPreferences(this);
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.cancelAll();
        startActivity(new Intent(this, WelcomeActivityNew.class));
        finishAffinity();
    }
    /**
     * End of code addition
     */
}
