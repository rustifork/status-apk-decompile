package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4870tj implements Lb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6734a;
    public final /* synthetic */ Context b;

    public C4870tj(Ej ej, Context context) {
        this.f6734a = ej;
        this.b = context;
    }

    @Override // com.inmobi.media.Lb
    public final void a() {
        this.f6734a.getListener().a();
    }

    @Override // com.inmobi.media.Lb
    public final void b(String str, String str2, String str3) {
        this.f6734a.b(str, str2, str3);
    }

    @Override // com.inmobi.media.Lb
    public final void a(String str, String message, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f6734a.a(str, message, str2);
    }

    @Override // com.inmobi.media.Lb
    public final void a(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(UnifiedMediationParams.KEY_CREATIVE_ID, this.f6734a.getCreativeId());
        intent.putExtra("impressionId", this.f6734a.getImpressionId());
        intent.putExtra(HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, this.f6734a.getPlacementId());
        intent.putExtra("isImmersive", this.f6734a.Y0);
        SparseArray sparseArray = InMobiAdActivity.t;
        Ej ej = this.f6734a;
        InMobiAdActivity.u = ej;
        if (ej.getPlacementType() == 0) {
            Context context = AbstractC4674mk.f6581a;
            Activity context2 = this.f6734a.getBannerHolderActivity().get();
            if (context2 == null) {
                context2 = this.b;
            }
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (!(context2 instanceof Activity)) {
                intent.setFlags(268435456);
            }
            context2.startActivity(intent);
            return;
        }
        intent.putExtra("supportBrowserLoader", true);
        Context context3 = AbstractC4674mk.f6581a;
        Context context4 = this.f6734a.getContainerContext();
        Intrinsics.checkNotNullParameter(context4, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context4 instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context4.startActivity(intent);
    }

    @Override // com.inmobi.media.Lb
    public final void a(String trackerName, Map macros) {
        Intrinsics.checkNotNullParameter(trackerName, "trackerName");
        Intrinsics.checkNotNullParameter(macros, "macros");
        Ej ej = this.f6734a;
        if (ej.e) {
            return;
        }
        ej.b(trackerName, macros);
    }
}
