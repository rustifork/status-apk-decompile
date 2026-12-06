package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdSet;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.tm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4873tm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4852t1 f6736a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public String f;

    public C4873tm(C4852t1 c4852t1, String str, String str2, String str3, String markupType) {
        Intrinsics.checkNotNullParameter(markupType, "markupType");
        this.f6736a = c4852t1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = markupType;
    }

    public final LinkedHashMap a() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C4852t1 c4852t1 = this.f6736a;
        if (c4852t1 != null) {
            linkedHashMap.put("adType", c4852t1.f6720a.m());
        }
        C4852t1 c4852t12 = this.f6736a;
        if (c4852t12 != null) {
            linkedHashMap.put("plId", Long.valueOf(c4852t12.f6720a.l.f6808a));
        }
        C4852t1 c4852t13 = this.f6736a;
        if (c4852t13 != null && (str = c4852t13.f6720a.l.f) != null) {
            linkedHashMap.put("plType", str);
        }
        C4852t1 c4852t14 = this.f6736a;
        String str2 = null;
        if (c4852t14 != null) {
            AdSet adSetS = c4852t14.f6720a.s();
            Boolean boolValueOf = adSetS != null ? Boolean.valueOf(adSetS.getIsRewarded()) : null;
            if (boolValueOf != null) {
                linkedHashMap.put("isRewarded", boolValueOf);
            }
        }
        String str3 = this.c;
        if (str3 != null) {
            linkedHashMap.put(UnifiedMediationParams.KEY_CREATIVE_ID, str3);
        }
        String str4 = this.b;
        if (str4 != null) {
            linkedHashMap.put("creativeType", str4);
        }
        linkedHashMap.put("markupType", this.e);
        String str5 = this.f;
        if (str5 != null) {
            str2 = str5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("triggerSource");
        }
        linkedHashMap.put("trigger", str2);
        C4852t1 c4852t15 = this.f6736a;
        if (c4852t15 != null && c4852t15.a().length() > 0) {
            linkedHashMap.put("metadataBlob", this.f6736a.a());
        }
        return linkedHashMap;
    }

    public final void b() {
        C4902um c4902um;
        AtomicBoolean atomicBoolean;
        C4852t1 c4852t1 = this.f6736a;
        if (c4852t1 == null || (c4902um = c4852t1.b) == null || (atomicBoolean = c4902um.f6755a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = a();
            linkedHashMapA.put("networkType", Y5.g());
            linkedHashMapA.put("errorCode", (short) 2177);
            String str = this.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("AdImpressionSuccessful", linkedHashMapA, EnumC4704nm.f6602a);
        }
    }

    public final void c() {
        C4902um c4902um;
        AtomicBoolean atomicBoolean;
        C4852t1 c4852t1 = this.f6736a;
        if (c4852t1 == null || (c4902um = c4852t1.b) == null || (atomicBoolean = c4902um.f6755a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = a();
            linkedHashMapA.put("networkType", Y5.g());
            linkedHashMapA.put("errorCode", (short) 0);
            String str = this.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("AdImpressionSuccessful", linkedHashMapA, EnumC4704nm.f6602a);
        }
    }
}
