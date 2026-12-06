package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes10.dex */
public interface AppLovinMAXNativeAdViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void destroyAd(T t);

    void loadAd(T t);

    void renderNativeAd(T t);

    void setAdUnitId(T t, String str);

    void setBoolLocalExtraParameters(T t, ReadableArray readableArray);

    void setCustomData(T t, String str);

    void setExtraParameters(T t, ReadableArray readableArray);

    void setPlacement(T t, String str);

    void setStrLocalExtraParameters(T t, ReadableArray readableArray);

    void updateAssetView(T t, double d, String str);
}
