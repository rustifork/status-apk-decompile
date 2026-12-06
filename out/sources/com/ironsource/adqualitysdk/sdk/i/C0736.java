package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ঽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0736 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1903;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0548 f1904;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ String f1905;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0812 f1906;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1907;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f1908;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0464 f1909;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1128 f1910;

    public C0736(C0617 c0617, C1128 c1128, AbstractC0464 abstractC0464, String str, boolean z, C0812 c0812, String str2, AbstractC0548 abstractC0548, Context context) {
        this.f1903 = c0617;
        this.f1910 = c1128;
        this.f1909 = abstractC0464;
        this.f1908 = str;
        this.f1907 = z;
        this.f1906 = c0812;
        this.f1905 = str2;
        this.f1904 = abstractC0548;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0530 c0530;
        boolean zMo10872;
        String str;
        String str2;
        C0812 c0812;
        C0812 c08122;
        if (this.f1903.f1578.get() || this.f1910 == null || C0617.m10947(this.f1903).contains(this.f1909) || (c0530 = this.f1903.f1569) == null) {
            return;
        }
        AbstractC5073n.m10815(new C0566(c0530, this.f1908, this.f1910, this.f1907));
        C1128 c1128 = this.f1910;
        synchronized (c1128) {
            zMo10872 = c1128.f3324.mo10872();
        }
        if (!zMo10872 && (c08122 = this.f1906) != null) {
            AbstractC5073n.m10819(c08122);
        }
        C0617 c0617 = this.f1903;
        C1128 c11282 = this.f1910;
        c0617.getClass();
        String strM11236 = c11282.m11236();
        if (strM11236 != null && AbstractC0806.m11022(IronSourceAdQuality.getSDKVersion(), strM11236) < 0) {
            AbstractC5073n.m10815(new C0742(this));
            return;
        }
        String strDecrypt = StringFog.decrypt("agGa6nyEavpbI5XqeIB75w==\n", "KW70hBnnHpU=\n");
        StringBuilder sbAppend = new StringBuilder().append(StringFog.decrypt("GogwnUc0dRYpjzeODg==\n", "U+ZZ6S5VGX8=\n")).append(this.f1905).append(StringFog.decrypt("+u2O5Ij5P9658IXngu4ukai/\n", "2p/rieeNWv4=\n"));
        if (this.f1907) {
            str = "lARXCxd7jtA=\n";
            str2 = "vGc2aH8e6vk=\n";
        } else {
            str = "I99W/pUzK74i\n";
            str2 = "C7kzivZbTto=\n";
        }
        String string = sbAppend.append(StringFog.decrypt(str, str2)).toString();
        int i = AbstractC0927.f2510;
        String strM10928 = AbstractC0542.m10928("a/AiTg==\n", "OKJubkAABDM=\n", new StringBuilder(), strDecrypt);
        AbstractC0522.m10911(strM10928, strM10928, string, false);
        AbstractC0548 abstractC0548 = this.f1904;
        HashMap mapMo10751 = abstractC0548.mo10751();
        abstractC0548.f1389 = mapMo10751;
        mapMo10751.put(AbstractC0548.f1385, new C0559(abstractC0548));
        abstractC0548.f1389.put(AbstractC0548.f1384, new C0553(abstractC0548));
        abstractC0548.f1389.put(AbstractC0548.f1383, new C0552(abstractC0548));
        if (this.f1910.m11235() && (c0812 = this.f1906) != null) {
            AbstractC5073n.m10819(c0812);
        }
        if (C1341.m11361().m11369()) {
            return;
        }
        C0617 c06172 = this.f1903;
        C1128 c11283 = this.f1910;
        String str3 = this.f1905;
        if (!c06172.f1578.get()) {
            String str4 = c11283.f3327.f2352;
            C0530 c05302 = c06172.f1569;
            if (c05302 != null) {
                AbstractC5073n.m10815(new C0575(c05302, str4, EnumC0597.f1534));
                AbstractC5073n.m10815(new C0815(c06172, c11283, str4, str3));
            }
        }
        if (this.f1903.m10965(this.f1910.f3327.f2352)) {
            return;
        }
        C0617.m10947(this.f1903).add(this.f1909);
    }
}
