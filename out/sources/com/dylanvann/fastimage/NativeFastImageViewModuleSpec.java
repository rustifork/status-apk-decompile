package com.dylanvann.fastimage;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class NativeFastImageViewModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "FastImageViewModule";

    @ReactMethod
    public abstract void clearDiskCache(Promise promise);

    @ReactMethod
    public abstract void clearMemoryCache(Promise promise);

    @ReactMethod
    public abstract void preload(ReadableArray readableArray);

    public NativeFastImageViewModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return "FastImageViewModule";
    }
}
