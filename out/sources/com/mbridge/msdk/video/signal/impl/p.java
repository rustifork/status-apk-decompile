package com.mbridge.msdk.video.signal.impl;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.mbridge.msdk.foundation.tools.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSRewardVideoV1Diff.java */
/* JADX INFO: loaded from: classes14.dex */
public class p extends g {
    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, new t(com.mbridge.msdk.foundation.controller.c.n().d()).a());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
