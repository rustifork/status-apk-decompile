package com.facebook.react.viewmanagers;

import android.view.View;
import com.appsflyer.AdRevenueScheme;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AppLovinMAXNativeAdViewManagerInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes10.dex */
public class AppLovinMAXNativeAdViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AppLovinMAXNativeAdViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AppLovinMAXNativeAdViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1925125831:
                if (str.equals("boolLocalExtraParameters")) {
                    b = 0;
                }
                break;
            case -1651727422:
                if (str.equals(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID)) {
                    b = 1;
                }
                break;
            case -1582182725:
                if (str.equals("customData")) {
                    b = 2;
                }
                break;
            case -791454182:
                if (str.equals("extraParameters")) {
                    b = 3;
                }
                break;
            case 698417920:
                if (str.equals("strLocalExtraParameters")) {
                    b = 4;
                }
                break;
            case 1792938725:
                if (str.equals(AdRevenueScheme.PLACEMENT)) {
                    b = 5;
                }
                break;
        }
        switch (b) {
            case 0:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setBoolLocalExtraParameters(t, (ReadableArray) obj);
                break;
            case 1:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setAdUnitId(t, obj != null ? (String) obj : null);
                break;
            case 2:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setCustomData(t, obj != null ? (String) obj : null);
                break;
            case 3:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setExtraParameters(t, (ReadableArray) obj);
                break;
            case 4:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setStrLocalExtraParameters(t, (ReadableArray) obj);
                break;
            case 5:
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).setPlacement(t, obj != null ? (String) obj : null);
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t, String str, ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "updateAssetView":
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).updateAssetView(t, readableArray.getDouble(0), readableArray.getString(1));
                break;
            case "loadAd":
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).loadAd(t);
                break;
            case "renderNativeAd":
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).renderNativeAd(t);
                break;
            case "destroyAd":
                ((AppLovinMAXNativeAdViewManagerInterface) this.mViewManager).destroyAd(t);
                break;
        }
    }
}
