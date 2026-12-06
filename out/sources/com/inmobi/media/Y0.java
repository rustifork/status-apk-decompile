package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Partner f6280a;

    static {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        String partnerKey = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getViewability().getOmidConfig().getPartnerKey();
        if (partnerKey.length() == 0) {
            partnerKey = "Inmobi";
        }
        Partner partnerCreatePartner = Partner.createPartner(partnerKey, a());
        Intrinsics.checkNotNullExpressionValue(partnerCreatePartner, "createPartner(...)");
        f6280a = partnerCreatePartner;
    }

    public static AdSessionContext a(String omsdkScript, List adVerifications, Map macros, String str, String customReferenceData) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        Intrinsics.checkNotNullParameter(omsdkScript, "omsdkScript");
        Intrinsics.checkNotNullParameter(adVerifications, "omidTrackers");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Intrinsics.checkNotNullParameter(customReferenceData, "customReferenceData");
        Intrinsics.checkNotNullParameter(adVerifications, "adVerifications");
        Intrinsics.checkNotNullParameter(macros, "macros");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(adVerifications, 10));
        Iterator it = adVerifications.iterator();
        while (it.hasNext()) {
            Bg bg = (Bg) it.next();
            try {
                String str2 = bg.f6797a;
                if (macros != null) {
                    String strReplace$default = str2;
                    for (Map.Entry entry : macros.entrySet()) {
                        strReplace$default = StringsKt.replace$default(strReplace$default, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
                    }
                    str2 = strReplace$default;
                }
                URL url = new URL(str2);
                String str3 = bg.c;
                String str4 = bg.d;
                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = (str3.length() <= 0 || !AbstractC4487g4.a(str4)) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str3, url, str4);
            } catch (MalformedURLException unused) {
                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = null;
            }
            arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
        }
        AdSessionContext adSessionContextCreateNativeAdSessionContext = AdSessionContext.createNativeAdSessionContext(f6280a, omsdkScript, CollectionsKt.filterNotNull(arrayList), str, customReferenceData);
        Intrinsics.checkNotNullExpressionValue(adSessionContextCreateNativeAdSessionContext, "createNativeAdSessionContext(...)");
        return adSessionContextCreateNativeAdSessionContext;
    }

    public static String a() {
        return "a" + StringsKt.replace$default("11.4.0", ".", "", false, 4, (Object) null);
    }
}
