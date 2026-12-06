package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ג, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0621 extends AbstractC0834 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1582;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f1583;

    public C0621(C1212 c1212, ArrayList arrayList) {
        this.f1582 = c1212;
        this.f1583 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("eEIxTWaLeQhjVTNcd4N7BHM=\n", "FyxwLhLiD2E=\n"), Arrays.asList(activity, bundle));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("adWsxFsvPSZywqnCXDI5IH/eiQ==\n", "Brvtpy9GS08=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("bPEEPQVMPwB35hU/BFYsDQ==\n", "A59FXnElSWk=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("Dfh8AKQG9oQW728GoxrtiAY=\n", "YpY9Y9BvgO0=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("kgf1SImQCa2JEOdKi5w2qo4d1UWenCywnB3R\n", "/Wm0K/35f8Q=\n"), Arrays.asList(activity, bundle));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("cwTtCtOp3FhoE/8dxrLeVHg=\n", "HGqsaafAqjE=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (C1212.m11288(this.f1582, activity, this.f1583)) {
            m10966(StringFog.decrypt("caWI0PMKaF1qsprH6BNuUXo=\n", "HsvJs4djHjQ=\n"), Collections.singletonList(activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, com.ironsource.adqualitysdk.sdk.i.InterfaceC0662
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10884(Activity activity) {
        m10966(StringFog.decrypt("1tLK2GDgwibMzuXNdObIFNbO7s9i3dI83Q==\n", "ubyLqBCyp1I=\n"), Collections.singletonList(activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, com.ironsource.adqualitysdk.sdk.i.InterfaceC0662
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10885(Activity activity) {
        m10966(StringFog.decrypt("AK0cTNcBAXkblzJ+xjEPcB2sKFLD\n", "b8NdPKdSZBc=\n"), Collections.singletonList(activity));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10966(String str, List list) {
        C1212.m11287(this.f1582, AbstractC0542.m10928("EMy2be4PE9sdxqRh+x8EzjSB\n", "Ua/CBJhmZ6I=\n", new StringBuilder(), str), true, false, list);
        AbstractC5073n.m10816(new C0625(this, str, list));
    }
}
