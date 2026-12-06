package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.AbstractC0522;
import com.ironsource.adqualitysdk.sdk.i.AbstractC0546;
import com.ironsource.adqualitysdk.sdk.i.AbstractC0806;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class ISAdQualityConfig {

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final HashMap f104;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final ISAdQualityDeviceIdType f105;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean f106;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final boolean f107;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String f108;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final ISAdQualityLogLevel f109;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final HashSet f110;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean f111;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean f112;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean f113;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f114;

    public ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, HashSet hashSet, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, HashMap map) {
        this.f114 = str;
        this.f113 = z;
        this.f112 = z2;
        this.f111 = z3;
        this.f109 = iSAdQualityLogLevel;
        this.f110 = hashSet;
        this.f108 = str2;
        this.f107 = z4;
        this.f106 = z5;
        this.f105 = iSAdQualityDeviceIdType;
        this.f104 = map;
    }

    @Deprecated
    public static ISAdQualityConfig merge(ISAdQualityConfig iSAdQualityConfig, ISAdQualityConfig iSAdQualityConfig2) {
        Builder builder = new Builder();
        if (iSAdQualityConfig.f113) {
            builder.setUserId(iSAdQualityConfig.f114);
        } else if (iSAdQualityConfig2.f113) {
            builder.setUserId(iSAdQualityConfig2.f114);
        }
        if (iSAdQualityConfig.f111) {
            builder.setTestMode(iSAdQualityConfig.f112);
        } else if (iSAdQualityConfig2.f111) {
            builder.setTestMode(iSAdQualityConfig2.f112);
        }
        if (iSAdQualityConfig.f106) {
            builder.setCoppa(iSAdQualityConfig.f107);
        } else if (iSAdQualityConfig2.f106) {
            builder.setCoppa(iSAdQualityConfig2.f107);
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = iSAdQualityConfig.f109;
        if (iSAdQualityLogLevel == null) {
            iSAdQualityLogLevel = iSAdQualityConfig2.f109;
        }
        builder.setLogLevel(iSAdQualityLogLevel);
        Iterator it = iSAdQualityConfig.f110.iterator();
        while (it.hasNext()) {
            builder.addAdQualityInitListener((ISAdQualityInitListener) it.next());
        }
        Iterator it2 = iSAdQualityConfig2.f110.iterator();
        while (it2.hasNext()) {
            builder.addAdQualityInitListener((ISAdQualityInitListener) it2.next());
        }
        String str = iSAdQualityConfig.f108;
        if (str != null) {
            builder.setInitializationSource(str);
        } else {
            String str2 = iSAdQualityConfig2.f108;
            if (str2 != null) {
                builder.setInitializationSource(str2);
            }
        }
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = iSAdQualityConfig.f105;
        if (iSAdQualityDeviceIdType == null) {
            iSAdQualityDeviceIdType = iSAdQualityConfig2.f105;
        }
        builder.setDeviceIdType(iSAdQualityDeviceIdType);
        HashMap map = new HashMap(iSAdQualityConfig2.f104);
        map.putAll(iSAdQualityConfig.f104);
        for (Map.Entry entry : map.entrySet()) {
            builder.setMetaData((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.build();
    }

    @Deprecated
    public Set<ISAdQualityInitListener> getAdQualityInitListeners() {
        return this.f110;
    }

    @Deprecated
    public boolean getCoppa() {
        return this.f107;
    }

    @Deprecated
    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f105;
    }

    @Deprecated
    public String getInitializationSource() {
        return this.f108;
    }

    @Deprecated
    public ISAdQualityLogLevel getLogLevel() {
        return this.f109;
    }

    @Deprecated
    public Map<String, String> getMetaData() {
        return this.f104;
    }

    @Deprecated
    public String getUserId() {
        return this.f114;
    }

    @Deprecated
    public boolean isTestMode() {
        return this.f112;
    }

    @Deprecated
    public boolean isUserIdSet() {
        return this.f113;
    }

    @Deprecated
    public static class Builder {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public String f125 = null;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public boolean f124 = false;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public boolean f123 = false;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public boolean f122 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public ISAdQualityLogLevel f121 = ISAdQualityLogLevel.INFO;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        public final HashSet f120 = new HashSet();

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        public String f119 = null;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public boolean f118 = false;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        public boolean f117 = false;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        public ISAdQualityDeviceIdType f116 = ISAdQualityDeviceIdType.NONE;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        public final HashMap f115 = new HashMap();

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public Builder addAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f120.add(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f125, this.f124, this.f123, this.f122, this.f121, this.f120, this.f119, this.f118, this.f117, this.f116, this.f115);
        }

        @Deprecated
        public Builder removeAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f120.remove(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            return addAdQualityInitListener(iSAdQualityInitListener);
        }

        @Deprecated
        public Builder setCoppa(boolean z) {
            this.f118 = z;
            this.f117 = true;
            return this;
        }

        @Deprecated
        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f116 = iSAdQualityDeviceIdType;
            return this;
        }

        @Deprecated
        public Builder setInitializationSource(String str) {
            if (AbstractC0806.m11025(str, 20)) {
                this.f119 = str;
                return this;
            }
            AbstractC0522.m10903("ISAdQualityConfig", "setInitializationSource( " + str + " ) init source must have length of 1-20");
            return this;
        }

        @Deprecated
        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f121 = iSAdQualityLogLevel;
            return this;
        }

        @Deprecated
        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                for (int i = 0; i < jSONObject.names().length(); i++) {
                    try {
                        String string = jSONObject.names().getString(i);
                        Object objOpt = jSONObject.opt(string);
                        if (objOpt instanceof String) {
                            setMetaData(string, (String) objOpt);
                        } else {
                            AbstractC0522.m10903("ISAdQualityConfig", "setMetaData( " + string + " , " + objOpt + " ) value must be a string");
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        @Deprecated
        public Builder setTestMode(boolean z) {
            this.f123 = z;
            this.f122 = true;
            return this;
        }

        @Deprecated
        public Builder setUserId(String str) {
            this.f125 = str;
            this.f124 = true;
            return this;
        }

        @Deprecated
        public Builder setMetaData(String str, String str2) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    if (!AbstractC0546.f1373.contains(str)) {
                        if (AbstractC0546.m10929(this.f115, str)) {
                            AbstractC0522.m10903("ISAdQualityConfig", "setMetaData( " + str + " , " + str2 + " ) limited to 5 meta data values. Ignoring meta data value.");
                            return this;
                        }
                        if (!AbstractC0806.m11025(str, 64) || !AbstractC0806.m11025(str2, 64)) {
                            AbstractC0522.m10903("ISAdQualityConfig", "setMetaData( " + str + " , " + str2 + " ) the length of both the key and the value should be between 1 and 64 characters.");
                            return this;
                        }
                    }
                    this.f115.put(str, str2);
                }
            } catch (Exception unused) {
            }
            return this;
        }
    }
}
