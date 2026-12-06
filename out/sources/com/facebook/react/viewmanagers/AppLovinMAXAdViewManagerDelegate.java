package com.facebook.react.viewmanagers;

import android.view.View;
import com.appsflyer.AdRevenueScheme;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AppLovinMAXAdViewManagerInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes10.dex */
public class AppLovinMAXAdViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AppLovinMAXAdViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AppLovinMAXAdViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -2079979014:
                if (str.equals("adFormat")) {
                    b = 0;
                }
                break;
            case -1925125831:
                if (str.equals("boolLocalExtraParameters")) {
                    b = 1;
                }
                break;
            case -1855343180:
                if (str.equals("loadOnMount")) {
                    b = 2;
                }
                break;
            case -1651727422:
                if (str.equals(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID)) {
                    b = 3;
                }
                break;
            case -1627832157:
                if (str.equals("adViewId")) {
                    b = 4;
                }
                break;
            case -1582182725:
                if (str.equals("customData")) {
                    b = 5;
                }
                break;
            case -791454182:
                if (str.equals("extraParameters")) {
                    b = 6;
                }
                break;
            case -428375137:
                if (str.equals("adaptiveBannerEnabled")) {
                    b = 7;
                }
                break;
            case -305636820:
                if (str.equals("autoRefresh")) {
                    b = 8;
                }
                break;
            case 698417920:
                if (str.equals("strLocalExtraParameters")) {
                    b = 9;
                }
                break;
            case 1792938725:
                if (str.equals(AdRevenueScheme.PLACEMENT)) {
                    b = 10;
                }
                break;
        }
        switch (b) {
            case 0:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setAdFormat(t, obj != null ? (String) obj : null);
                break;
            case 1:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setBoolLocalExtraParameters(t, (ReadableArray) obj);
                break;
            case 2:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setLoadOnMount(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 3:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setAdUnitId(t, obj != null ? (String) obj : null);
                break;
            case 4:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setAdViewId(t, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 5:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setCustomData(t, obj != null ? (String) obj : null);
                break;
            case 6:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setExtraParameters(t, (ReadableArray) obj);
                break;
            case 7:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setAdaptiveBannerEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 8:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setAutoRefresh(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 9:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setStrLocalExtraParameters(t, (ReadableArray) obj);
                break;
            case 10:
                ((AppLovinMAXAdViewManagerInterface) this.mViewManager).setPlacement(t, obj != null ? (String) obj : null);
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
        if (str.equals("loadAd")) {
            ((AppLovinMAXAdViewManagerInterface) this.mViewManager).loadAd(t);
        } else if (str.equals("destroy")) {
            ((AppLovinMAXAdViewManagerInterface) this.mViewManager).destroy(t);
        }
    }
}
