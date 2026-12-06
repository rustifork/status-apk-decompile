package com.applovin.mediation.ads;

import android.content.Context;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q7;
import com.applovin.impl.sdk.l;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes9.dex */
public class MaxAppOpenAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxFullscreenAdImpl f5159a;

    public MaxAppOpenAd(String str) {
        this(str, l.p());
    }

    public void destroy() {
        this.f5159a.logApiCall("destroy()");
        this.f5159a.destroy();
    }

    public String getAdUnitId() {
        return this.f5159a.getAdUnitId();
    }

    public boolean isLoading() {
        boolean zIsLoading = this.f5159a.isLoading();
        this.f5159a.logApiCall("isLoading() " + zIsLoading + " for ad unit id " + this.f5159a.getAdUnitId());
        return zIsLoading;
    }

    public boolean isReady() {
        boolean zIsReady = this.f5159a.isReady();
        this.f5159a.logApiCall("isReady() " + zIsReady + " for ad unit id " + this.f5159a.getAdUnitId());
        return zIsReady;
    }

    public boolean isShowing() {
        boolean zIsShowing = this.f5159a.isShowing();
        this.f5159a.logApiCall("isShowing() " + zIsShowing + " for ad unit id " + this.f5159a.getAdUnitId());
        return zIsShowing;
    }

    public void loadAd() {
        this.f5159a.logApiCall("loadAd()");
        this.f5159a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f5159a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f5159a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f5159a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f5159a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f5159a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f5159a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f5159a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f5159a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f5159a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f5159a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f5159a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f5159a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f5159a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f5159a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
        showAd(null);
    }

    public String toString() {
        return "" + this.f5159a;
    }

    @Deprecated
    public MaxAppOpenAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str) {
        showAd(str, null);
    }

    @Deprecated
    public MaxAppOpenAd(String str, AppLovinSdk appLovinSdk) {
        this(str, appLovinSdk, l.p());
    }

    public void showAd(String str, String str2) {
        this.f5159a.logApiCall("showAd(placement=" + str + ", customData=" + str2 + ")");
        q7.b(str2, "MaxAppOpenAd");
        this.f5159a.showAd(str, str2, null);
    }

    private MaxAppOpenAd(String str, AppLovinSdk appLovinSdk, Context context) {
        a.logApiCall("MaxAppOpenAd", "MaxAppOpenAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        this.f5159a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", appLovinSdk.a(), context);
    }
}
