package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾌ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1360 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1341 f4108;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ISAdQualitySegment f4109;

    public C1360(C1341 c1341, ISAdQualitySegment iSAdQualitySegment) {
        this.f4108 = c1341;
        this.f4109 = iSAdQualitySegment;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        C1341 c1341 = this.f4108;
        synchronized (c1341) {
            z = c1341.f4056;
        }
        if (!z) {
            AbstractC0522.m10903(StringFog.decrypt("OTvQcdtO7QgBDMVP\n", "eF+BBLoihHw=\n"), StringFog.decrypt("zn852n0wkHf5PiSYbn2GfPk+et1AQ6J23Gs2kWBkmjLeWhzdYGPDfOJqd5RneZd77HI+h2x0zQ==\n", "jR5X/QkQ4xI=\n"));
            return;
        }
        C0800 c0800 = this.f4108.f4040;
        if (c0800 != null) {
            ISAdQualitySegment iSAdQualitySegment = this.f4109;
            C0962 c0962 = c0800.f2165;
            String strDecrypt = StringFog.decrypt("0GXxinqpdM/GbvE=\n", "owCF1QnME6I=\n");
            JSONObject jSONObject = new JSONObject(iSAdQualitySegment.getCustomData());
            try {
                if (!TextUtils.isEmpty(iSAdQualitySegment.getName())) {
                    jSONObject.put(StringFog.decrypt("3bj+dQ==\n", "rt+QGKh8vw4=\n"), iSAdQualitySegment.getName());
                }
                if (iSAdQualitySegment.getAge() != -1) {
                    jSONObject.put(StringFog.decrypt("c/riYA==\n", "AJuFBQr/AWE=\n"), iSAdQualitySegment.getAge());
                }
                if (!TextUtils.isEmpty(iSAdQualitySegment.getGender())) {
                    jSONObject.put(StringFog.decrypt("S/pDtA==\n", "OJ0m2vfUGHo=\n"), iSAdQualitySegment.getGender());
                }
                if (iSAdQualitySegment.getLevel() != -1) {
                    jSONObject.put(StringFog.decrypt("ru8Ciw==\n", "3YN055A8uO0=\n"), iSAdQualitySegment.getLevel());
                }
                if (iSAdQualitySegment.getIsPaying() != null) {
                    jSONObject.put(StringFog.decrypt("8DPhQg==\n", "g0OAO7vt2Ls=\n"), iSAdQualitySegment.getIsPaying().get());
                }
                if (iSAdQualitySegment.getInAppPurchasesTotal() != -1.0d) {
                    jSONObject.put(StringFog.decrypt("/rGLxx4=\n", "jdjqt2rGylI=\n"), iSAdQualitySegment.getInAppPurchasesTotal());
                }
                if (iSAdQualitySegment.getUserCreationDate() != 0) {
                    jSONObject.put(StringFog.decrypt("KvRV4A==\n", "WYE2hCJLMmk=\n"), iSAdQualitySegment.getUserCreationDate());
                }
            } catch (JSONException unused) {
            }
            c0962.m11141(strDecrypt, jSONObject);
        }
    }
}
