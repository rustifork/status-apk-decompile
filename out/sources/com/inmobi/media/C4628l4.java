package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: renamed from: com.inmobi.media.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4628l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6544a;
    public final C4938w4 b;
    public final Z9 c;
    public final MutableSharedFlow d;
    public Job e;
    public View f;
    public C5011yn g;
    public Zk h;
    public AbstractC4771q4 i;
    public final C4911v4 j;

    public C4628l4(Context context, CoroutineScope coroutineScope, C4938w4 companionTelemetryHelper, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(companionTelemetryHelper, "companionTelemetryHelper");
        this.f6544a = coroutineScope;
        this.b = companionTelemetryHelper;
        this.c = z9;
        this.d = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.i = C4686n4.f6589a;
        this.j = new C4911v4(context, z9);
    }

    public final void a(ArrayList companionAds) {
        Intrinsics.checkNotNullParameter(companionAds, "companionAds");
        if (companionAds.isEmpty()) {
            return;
        }
        if (!Intrinsics.areEqual(this.i, C4686n4.f6589a)) {
            String str = "Calling Inflate on Invalid State: " + this.i;
        } else {
            Map mapA = AbstractC4929vm.a(this.b.f6788a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("CompanionAdAvailable", mapA, EnumC4704nm.f6602a);
            this.e = BuildersKt__Builders_commonKt.launch$default(this.f6544a, null, null, new C4599k4(this, companionAds, null), 3, null);
        }
    }

    public final void b() {
        View view = this.f;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.media.l4$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4628l4.a(this.f$0, view2);
                }
            });
        }
    }

    public static final void a(C4628l4 c4628l4, View view) {
        C5011yn c5011yn = c4628l4.g;
        if (c5011yn != null) {
            List listPlus = CollectionsKt.plus((Collection) c5011yn.b, (Iterable) c5011yn.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPlus) {
                if (Intrinsics.areEqual(((C4949wf) obj).b, CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C4949wf) it.next()).f6797a);
            }
            AbstractC4772q5.a(c4628l4.d, c4628l4.f6544a, new C4799r4(arrayList2));
        }
    }

    public final void a() {
        ViewParent parent;
        Z9 z9 = this.c;
        if (z9 != null) {
            z9.a("CompanionAdManager", "destroy");
        }
        Zk zk = this.h;
        if (zk != null) {
            Picasso picasso = Ug.f6208a;
            Ug.b(zk.f6316a).cancelTag(zk.c);
        }
        AbstractC4547i7.a(this.e);
        View view = this.f;
        if (view != null && (parent = view.getParent()) != null) {
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.f);
            }
        }
        this.e = null;
        this.h = null;
        this.f = null;
        this.i = C4686n4.f6589a;
    }
}
