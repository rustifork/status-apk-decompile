package com.bytedance.sdk.openadsdk.tV;

import com.bytedance.sdk.openadsdk.tV.EO.IlO;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static final String IlO = IlO.InterfaceC0301IlO.IlO;
    public static final String MY = IlO.InterfaceC0301IlO.MY;
    public static final String EO = IlO.InterfaceC0301IlO.EO;
    public static final String tV = IlO.InterfaceC0301IlO.tV;
    public static final String Cc = IlO.InterfaceC0301IlO.Cc;
    public static final String vCE = IlO.InterfaceC0301IlO.vCE;
    public static final Set<String> Bc = new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "show", "insight_log"));

    public static class IlO {
        public static String EO = "direct";
        public static String IlO = "openDetailPage";
        public static String MY = "openAdLandPageLinks";
        public static String tV = "saLandingPageLinks";
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tV.MY$MY, reason: collision with other inner class name */
    public static class C0305MY {
        public static int EO = 100;
        public static int IlO = 1;
        public static int MY = 2;
    }

    public static boolean IlO(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
