package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.AbstractC0522;
import com.ironsource.adqualitysdk.sdk.i.AbstractC0806;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class ISAdQualitySegment {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final HashMap f144;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final double f145;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final long f146;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final AtomicBoolean f147;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int f148;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f149;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int f150;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f151;

    @Deprecated
    public static class Builder {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public String f157;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public String f159;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public int f158 = -1;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public int f156 = -1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public AtomicBoolean f155 = null;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        public long f154 = 0;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        public double f153 = -1.0d;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public final HashMap f152 = new HashMap();

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f159, this.f158, this.f157, this.f156, this.f155, this.f153, this.f154, new HashMap(this.f152));
        }

        @Deprecated
        public Builder setAge(int i) {
            if (i == 0) {
                return this;
            }
            if (i < 1 || i > 199) {
                AbstractC0522.m10903("ISAdQualitySegment Builder", "setAge( " + i + " ) age must be between 1-199");
                return this;
            }
            this.f158 = i;
            return this;
        }

        @Deprecated
        public Builder setCustomData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            try {
                if (this.f152.size() >= 5) {
                    AbstractC0522.m10903("ISAdQualitySegment Builder", "setCustomData( " + str + " , " + str2 + " ) limited to 5 custom values. Ignoring custom value.");
                    return this;
                }
                boolean zMatches = false;
                if (TextUtils.isEmpty(str) ? false : str.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"))) {
                    if (!TextUtils.isEmpty(str2)) {
                        zMatches = str2.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"));
                    }
                    if (zMatches && AbstractC0806.m11025(str, 32) && AbstractC0806.m11025(str2, 32)) {
                        this.f152.put("sgct_" + str, str2);
                        return this;
                    }
                }
                AbstractC0522.m10903("ISAdQualitySegment Builder", "setCustomData( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length");
                return this;
            } catch (Exception e) {
                e.printStackTrace();
                return this;
            }
        }

        @Deprecated
        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Locale locale = Locale.ENGLISH;
            if (str.toLowerCase(locale).equals("male") || str.toLowerCase(locale).equals("female")) {
                this.f157 = str.toLowerCase(locale);
                return this;
            }
            AbstractC0522.m10903("ISAdQualitySegment Builder", "setGender( " + str + " ) is invalid");
            return this;
        }

        @Deprecated
        public Builder setInAppPurchasesTotal(double d) {
            if (d < 0.0d || d >= 999999.99d) {
                AbstractC0522.m10903("ISAdQualitySegment Builder", "setIAPTotal( " + d + " ) iapt must be between 0-999999.99");
                return this;
            }
            this.f153 = Math.floor(d * 100.0d) / 100.0d;
            return this;
        }

        @Deprecated
        public Builder setIsPaying(boolean z) {
            if (this.f155 == null) {
                this.f155 = new AtomicBoolean();
            }
            this.f155.set(z);
            return this;
        }

        @Deprecated
        public Builder setLevel(int i) {
            if (i == 0) {
                return this;
            }
            if (i <= 0 || i >= 999999) {
                AbstractC0522.m10903("ISAdQualitySegment Builder", "setLevel( " + i + " ) level must be between 1-999999");
                return this;
            }
            this.f156 = i;
            return this;
        }

        @Deprecated
        public Builder setSegmentName(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if ((TextUtils.isEmpty(str) ? false : str.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"))) && AbstractC0806.m11025(str, 32)) {
                this.f159 = str;
                return this;
            }
            AbstractC0522.m10903("ISAdQualitySegment Builder", "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length");
            return this;
        }

        @Deprecated
        public Builder setUserCreationDate(long j) {
            if (j == 0) {
                return this;
            }
            if (j > 0) {
                this.f154 = j;
                return this;
            }
            AbstractC0522.m10903("ISAdQualitySegment Builder", "setUserCreationDate( " + j + " ) is an invalid timestamp");
            return this;
        }
    }

    public ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, HashMap map) {
        this.f151 = str;
        this.f150 = i;
        this.f149 = str2;
        this.f148 = i2;
        this.f147 = atomicBoolean;
        this.f145 = d;
        this.f146 = j;
        this.f144 = map;
    }

    @Deprecated
    public int getAge() {
        return this.f150;
    }

    @Deprecated
    public Map<String, String> getCustomData() {
        return this.f144;
    }

    @Deprecated
    public String getGender() {
        return this.f149;
    }

    @Deprecated
    public double getInAppPurchasesTotal() {
        return this.f145;
    }

    @Deprecated
    public AtomicBoolean getIsPaying() {
        return this.f147;
    }

    @Deprecated
    public int getLevel() {
        return this.f148;
    }

    @Deprecated
    public String getName() {
        return this.f151;
    }

    @Deprecated
    public long getUserCreationDate() {
        return this.f146;
    }
}
