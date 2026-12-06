package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Т, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnLayoutChangeListenerC0560 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0524 f1403;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Object f1404;

    public ViewOnLayoutChangeListenerC0560(AbstractC0524 abstractC0524, Object obj) {
        this.f1403 = abstractC0524;
        this.f1404 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            ArrayList arrayList = new ArrayList();
            this.f1403.mo10812(this.f1404, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            View viewMo10810 = this.f1403.mo10810(this.f1404);
            if (viewMo10810 != null && !this.f1403.f1239.f1355) {
                viewMo10810.removeOnLayoutChangeListener(this);
            }
            this.f1403.m10916(this.f1404, arrayList);
            this.f1403.mo10794(new JSONObject(), (WebView) arrayList.get(0), this.f1404);
        } catch (Throwable th) {
            AbstractC1303.m11318(StringFog.decrypt("Gv6RVjHQ8oA55bxeCtLugTDujw==\n", "XIv9OkKzgOU=\n"), StringFog.decrypt("PVc7QwDnQiVYSidgE75EPgxmIU0coE4=\n", "eCVJLHLHK0s=\n"), th, false);
        }
    }
}
