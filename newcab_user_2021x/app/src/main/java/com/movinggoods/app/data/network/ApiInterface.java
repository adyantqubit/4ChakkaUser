package com.movinggoods.app.data.network;

import com.akexorcist.googledirection.model.Direction;
import com.google.gson.JsonObject;
import com.movinggoods.app.data.network.model.AccountResponse;
import com.movinggoods.app.data.network.model.AddWallet;
import com.movinggoods.app.data.network.model.AddressResponse;
import com.movinggoods.app.data.network.model.BrainTreeResponse;
import com.movinggoods.app.data.network.model.CancelResponse;
import com.movinggoods.app.data.network.model.Card;
import com.movinggoods.app.data.network.model.CheckSumData;
import com.movinggoods.app.data.network.model.CheckVersion;
import com.movinggoods.app.data.network.model.Coupon;
import com.movinggoods.app.data.network.model.DataResponse;
import com.movinggoods.app.data.network.model.Datum;
import com.movinggoods.app.data.network.model.DisputeResponse;
import com.movinggoods.app.data.network.model.EstimateFare;
import com.movinggoods.app.data.network.model.ForgotResponse;
import com.movinggoods.app.data.network.model.ForgotResponse1;
import com.movinggoods.app.data.network.model.Help;
import com.movinggoods.app.data.network.model.Message;
import com.movinggoods.app.data.network.model.NotificationManager;
import com.movinggoods.app.data.network.model.PhoneOtpResponse;
import com.movinggoods.app.data.network.model.PromoResponse;
import com.movinggoods.app.data.network.model.Provider;
import com.movinggoods.app.data.network.model.RegisterResponse;
import com.movinggoods.app.data.network.model.Rental;
import com.movinggoods.app.data.network.model.Service;
import com.movinggoods.app.data.network.model.SettingsResponse;
import com.movinggoods.app.data.network.model.Token;
import com.movinggoods.app.data.network.model.User;
import com.movinggoods.app.data.network.model.WalletResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.reactivex.Completable;
import io.reactivex.Observable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

public interface ApiInterface {

//    @GET("nearbysearch/json?key="+ (R.string.google_key) +"&sensor=true&radius=50")
//    Observable<Object> doPlaces(@Query(value = "type", encoded = true) String type,
//                                @Query(value = "location", encoded = true) String location,
//                                @Query(value = "keyword", encoded = true) String key);

    @FormUrlEncoded
    @POST("api/user/checkversion")
    Observable<CheckVersion> checkversion(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/signup")
    Observable<RegisterResponse> register(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/register_otp")
    Observable<PhoneOtpResponse> registerOtp(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/socialsignup")
    Observable<Token> socialsignup(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/auth/google")
    Observable<Token> loginGoogle(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/auth/facebook")
    Observable<Token> loginFacebook(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/oauth/token")
    Observable<Token> login(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("/oauth/token")
    Observable<Token> refreshLogin(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/forgot/password")
    Observable<ForgotResponse> forgotPassword(@Field("mobile") String email);

    @FormUrlEncoded
    @POST("api/user/forgot/password/email")
    Observable<ForgotResponse1> forgotPassword1(@Field("email") String mobile);


    @FormUrlEncoded
    @POST("api/user/reset/password")
    Observable<Object> resetPassword(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/verify")
    Observable<Object> verifyEmail(@Field("email") String email);

    @GET("api/user/details")
    Observable<User> profile();

    @GET("api/user/details")
    Observable<User> profile1();
    @FormUrlEncoded
    @POST("api/user/logout")
    Observable<Object> logout(@Field("id") String id);

    @FormUrlEncoded
    @POST("api/user/change/password")
    Observable<Object> changePassword(@FieldMap HashMap<String, Object> params);

    @GET("api/user/request/check")
    Observable<DataResponse> checkStatus();

    @GET("api/user/show/providers")
    Observable<List<Provider>> providers(@QueryMap HashMap<String, Object> params);

    @Multipart
    @POST("api/user/update/profile")
    Observable<User>
    editProfile(@PartMap() Map<String, RequestBody> partMap, @Part MultipartBody.Part filename);

    @GET("api/user/services")
    Observable<List<Service>> services();

    @GET("api/user/rental/logic")
    Observable<List<Rental>> rentals();

    /*@GET("api/user/estimated/fare")
    Observable<EstimateFare> estima2teFare(@QueryMap Map<String, Object> params);*/

    @GET("api/user/estimated/fare")
    Call<EstimateFare> estimateFare(@QueryMap Map<String, Object> params);

    @GET("api/user/estimated/fare")
    Observable<EstimateFare> estimateFare2(@QueryMap Map<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/send/request")
    Observable<Object> sendRequest(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/cancel/request")
    Observable<Object> cancelRequest(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/update/request")
    Observable<Object> updateRequest(@FieldMap HashMap<String, Object> params);

//    @GET("api/user/service/geo_fencing")
//    Observable<RateCardResponse> estimateFareService(@QueryMap Map<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/payment")
    Observable<Message> payment(@FieldMap HashMap<String, Object> params);


    @FormUrlEncoded
    @POST("api/user/payment1")
    Observable<Message> payment1(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/payment/success")
    Observable<Object> paymentSuccess(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/rate/provider")
    Observable<Object> rate(@FieldMap HashMap<String, Object> params);

    @GET("api/user/trips")
    Observable<List<Datum>> pastTrip();

    @GET("api/user/trip/details")
    Observable<List<Datum>> pastTripDetails(@Query("request_id") Integer requestId);

    @GET("api/user/upcoming/trips")
    Observable<List<Datum>> upcomingTrip();

    @GET("api/user/upcoming/trip/details")
    Observable<List<Datum>> upcomingTripDetails(@Query("request_id") Integer requestId);

    @FormUrlEncoded
    @POST("api/user/dispute")
    Observable<Object> dispute(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/dispute-list")
    Observable<List<DisputeResponse>> getDispute(@Field("dispute_type") String dispute_type);

    @FormUrlEncoded
    @POST("api/user/drop-item")
    Observable<Object> dropItem(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/card")
    Observable<Object> card(@Field("stripe_token") String stripeToken);

    @GET("api/user/card")
    Observable<List<Card>> card();

    @GET("api/user/braintree/token")
    Observable<BrainTreeResponse> getBraintreeToken();

    @FormUrlEncoded
    @POST("api/user/card/destroy")
    Observable<Object> deleteCard(@Field("card_id") String cardId, @Field("_method") String method);

    @FormUrlEncoded
    @POST("api/user/add/money")
    Observable<AddWallet> addMoney(@FieldMap HashMap<String, Object> params);

//    @FormUrlEncoded
//    @POST("api/user/add/money")
//    Observable<PaytmObject> addMoneyPaytm(@FieldMap HashMap<String, Object> params);

    @FormUrlEncoded
    @POST("api/user/addmoney")
    Observable<AddWallet> addRazMoney(@Field("amount") String amount);

    @GET("api/user/help")
    Observable<Help> help();

    @FormUrlEncoded
    @POST("api/user/promocode/add")
    Observable<Object> coupon(@Field("promocode") String promoCode);

    @GET("api/user/promocodes")
    Observable<List<Coupon>> coupon();

    @FormUrlEncoded
    @POST("api/user/location")
    Observable<Object> addAddress(@FieldMap HashMap<String, Object> params);

    @GET("api/user/location")
    Observable<AddressResponse> address();


    @FormUrlEncoded
    @POST("api/user/direction")
    Observable<Direction> getDirection(
            @Field("s_latitude") String s_latitude,
            @Field("s_longitude") String s_longitude,
            @Field("d_latitude") String d_latitude,
            @Field("d_longitude") String d_longitude

    );

    @DELETE("api/user/location" + "/" + "{id}")
    Observable<Object> deleteAddress(@Path("id") Integer id);

    @GET("api/user/wallet/passbook")
    Observable<WalletResponse> wallet();

    @GET("api/user/promocodes_list")
    Observable<PromoResponse> promocodesList();

    @FormUrlEncoded
    @POST("api/user/chat")
    Observable<Object> postChatItem(
            @Field("sender") String sender,
            @Field("user_id") String user_id,
            @Field("message") String message);

    @FormUrlEncoded
    @POST("api/user/update/language")
    Observable<Object> postChangeLanguage(@Field("language") String language);

    @FormUrlEncoded
    @POST("api/user/verify-credentials")
    Observable<Object> verifyCredentials(@Field("mobile") String mobileNumber, @Field("country_code") String countryCode);

    @GET("api/user/reasons")
    Observable<List<CancelResponse>> getCancelReasons();

    @GET("api/user/settings")
    Observable<SettingsResponse> getSettings();

    @GET("api/user/notifications/user")
    Observable<List<NotificationManager>> getNotificationManager();

    @FormUrlEncoded
    @POST("api/user/extend/trip")
    Observable<Object> extendTrip(@FieldMap HashMap<String, Object> params);


    @FormUrlEncoded
    @POST("api/user/payu/response")
    Observable<CheckSumData> payuMoneyChecksum();

	/**
	*Added By Ashish
	*/
    @GET("api/user/ongoing_rides")
    Observable<List<Datum>> ongoingRides();

    Completable verifyReferralCode(String referral_code);
    /**
     *Added By Ashish
     */
    @FormUrlEncoded
    @POST("api/user/checkPhoneExists")
    Observable<JsonObject> checkPhoneExists(@Field("email") String email);

    @FormUrlEncoded
    @POST("api/user/checkPhoneExists")
    Observable<JsonObject> checkPhoneExistsBeforeForgotPassword(@Field("email") String email);
    /**
     *Added By Ashish
     */
    @FormUrlEncoded
    @POST("api/user/oauth/token/otp/phone")
    Observable<Token> loginUsingOTPOnPhone(@FieldMap HashMap<String, Object> params);

    /**
     * Added by Ashish on 25-09-2022
     * Issue No - Chakka-92
     * Reason - Payment gateway integration
     */

    @FormUrlEncoded
    @POST("api/user/createCashfreeOrder")
    Observable<JsonObject> createCashfreeOrder(@Field("amount") String amount);

    @FormUrlEncoded
    @POST("api/user/addMoneyCashfree")
    Observable<AddWallet> addMoneyCashfree(@Field("amount") String amount);

    @GET("api/user/account")
    Observable<AccountResponse> getAccount();
    @POST("api/user/account")
    Observable<AccountResponse> addAccount(@QueryMap Map<String, String> params);

    @POST("api/user/withdrawAmount")
    Observable<Object> withdrawAmount(@QueryMap Map<String, String> params);

    /**
     * End of code addition
     */
//    @FormUrlEncoded
//    @POST("api/user/payment")
//    Observable<PaytmObject> payTmChecksum(@Field("request_id")String request_id,@Field("payment_mode")String payment_mode);

}


