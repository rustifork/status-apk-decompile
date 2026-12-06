package com.amazon.device.simplesignin;

import android.content.Context;
import android.util.Log;
import com.amazon.device.simplesignin.a.c;
import com.amazon.device.simplesignin.model.RequestId;
import com.amazon.device.simplesignin.model.request.LinkUserAccountRequest;
import com.amazon.device.simplesignin.model.request.SSIEventRequest;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class SimpleSignInService {
    public static final String SDK_VERSION = "1.0.0";
    private static final String TAG = "SimpleSignInService";

    static {
        Log.i(TAG, "Amazon Simple Sign-In SDK initializing. SDK version : 1.0.0");
    }

    public static void registerResponseHandler(Context context, ISimpleSignInResponseHandler iSimpleSignInResponseHandler) {
        if (context == null) {
            throw new NullPointerException("appContext is marked non-null but is null");
        }
        if (iSimpleSignInResponseHandler == null) {
            throw new NullPointerException("responseHandler is marked non-null but is null");
        }
        c.a().a(context, iSimpleSignInResponseHandler);
    }

    public static RequestId getUserAndLinks(String str) {
        if (str == null) {
            throw new NullPointerException("identityProviderName is marked non-null but is null");
        }
        return c.a().a(str);
    }

    public static RequestId linkUserAccount(LinkUserAccountRequest linkUserAccountRequest) {
        if (linkUserAccountRequest == null) {
            throw new NullPointerException("linkUserAccountRequest is marked non-null but is null");
        }
        return c.a().a(linkUserAccountRequest);
    }

    public static RequestId showLoginSelection(Map<String, String> map) {
        if (map == null) {
            throw new NullPointerException("loginNames is marked non-null but is null");
        }
        return c.a().a(map);
    }

    public static String getSDKMode() {
        return c.a().b();
    }

    public static RequestId recordMetricEvent(SSIEventRequest sSIEventRequest) {
        if (sSIEventRequest == null) {
            throw new NullPointerException("ssiEventRequest is marked non-null but is null");
        }
        return c.a().a(sSIEventRequest);
    }
}
