package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1046 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public boolean f3100;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public boolean f3101;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public boolean f3102;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object f3103;

    public C1046(Object obj) {
        this.f3103 = obj;
    }

    public final String toString() {
        return this.f3103 instanceof String ? AbstractC1169.m11281("NQ==\n", "F3NONGUEM0Q=\n", new StringBuilder().append(StringFog.decrypt("Ow==\n", "GeGvP1A69n8=\n")).append(this.f3103)) : this.f3103 + "";
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Number m11167() {
        Object obj = this.f3103;
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m11168() {
        Object obj = this.f3103;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() != 0;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() != 0;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() != 0.0d;
        }
        if (obj instanceof String) {
            return !TextUtils.isEmpty((String) obj);
        }
        return true;
    }
}
