package com.ironsource.adqualitysdk.sdk;

import com.ironsource.adqualitysdk.sdk.i.AbstractC1138;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class ISAdQualityCustomMediationRevenue {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final JSONObject f126;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String f127;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final double f128;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ISAdQualityAdType f129;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ISAdQualityMediationNetwork f130;

    @Deprecated
    public static class Builder {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public JSONObject f131;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public String f132;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public double f133;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public ISAdQualityMediationNetwork f135 = ISAdQualityMediationNetwork.UNKNOWN;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public ISAdQualityAdType f134 = ISAdQualityAdType.UNKNOWN;

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f135, this.f134, this.f133, this.f132, this.f131);
        }

        @Deprecated
        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f134 = iSAdQualityAdType;
            return this;
        }

        @Deprecated
        public Builder setCustomData(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f131 = AbstractC1138.m11246(jSONObject, false);
            }
            return this;
        }

        @Deprecated
        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f135 = iSAdQualityMediationNetwork;
            return this;
        }

        @Deprecated
        public Builder setPlacement(String str) {
            this.f132 = str;
            return this;
        }

        @Deprecated
        public Builder setRevenue(double d) {
            this.f133 = d;
            return this;
        }
    }

    public ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str, JSONObject jSONObject) {
        this.f130 = iSAdQualityMediationNetwork;
        this.f129 = iSAdQualityAdType;
        this.f128 = d;
        this.f127 = str;
        this.f126 = jSONObject;
    }

    @Deprecated
    public ISAdQualityAdType getAdType() {
        return this.f129;
    }

    @Deprecated
    public JSONObject getCustomData() {
        return this.f126;
    }

    @Deprecated
    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f130;
    }

    @Deprecated
    public String getPlacement() {
        return this.f127;
    }

    @Deprecated
    public double getRevenue() {
        return this.f128;
    }
}
