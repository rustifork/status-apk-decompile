package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ἲ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1092 implements k1 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3199;

    public C1092(C1005 c1005) {
        this.f3199 = c1005;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10795(View view) {
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10796(View view) {
        boolean z;
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            z = c1341M11361.f4054;
        }
        if (z) {
            this.f3199.m11159();
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getContext() instanceof Activity) {
                ViewGroup viewGroup2 = (ViewGroup) ((Activity) viewGroup.getContext()).findViewById(R.id.content);
                this.f3199.getClass();
                if (viewGroup2 != null) {
                    ViewGroup viewGroup3 = viewGroup2;
                    while (true) {
                        if (viewGroup2 != null) {
                            ViewParent parent = viewGroup2.getParent();
                            if (parent != viewGroup) {
                                if (!(parent instanceof ViewGroup)) {
                                    break;
                                }
                                viewGroup3 = viewGroup2;
                                viewGroup2 = (ViewGroup) parent;
                            } else if (viewGroup3 == viewGroup2) {
                                break;
                            } else {
                                viewGroup = viewGroup3;
                            }
                        } else {
                            break;
                        }
                    }
                    viewGroup = viewGroup2;
                }
            }
            C1005 c1005 = this.f3199;
            c1005.getClass();
            C1005.m11158(c1005, viewGroup, new ViewOnLayoutChangeListenerC1074(c1005, viewGroup));
        }
    }
}
