package com.craftstudiodev.tiktokbusiness;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class NativeExpoTikTokBusinessSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "ExpoTikTokBusiness";

    @ReactMethod
    public abstract void identify(String str, String str2, String str3, String str4);

    @ReactMethod
    public abstract void initialize(String str, String str2, String str3, boolean z, Promise promise);

    @ReactMethod
    public abstract void logout();

    @ReactMethod
    public abstract void setTrackingEnabled(boolean z);

    @ReactMethod
    public abstract void trackEvent(String str, String str2, Promise promise);

    public NativeExpoTikTokBusinessSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return NAME;
    }
}
