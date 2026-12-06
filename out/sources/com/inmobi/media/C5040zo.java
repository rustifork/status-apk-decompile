package com.inmobi.media;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5040zo extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bo f6869a;
    public final /* synthetic */ C4628l4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5040zo(Bo bo, C4628l4 c4628l4, Continuation continuation) {
        super(2, continuation);
        this.f6869a = bo;
        this.b = c4628l4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C5040zo(this.f6869a, this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C5040zo(this.f6869a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws C4571j4 {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Z9 z9 = this.f6869a.e;
        if (z9 != null) {
            z9.a("VideoExperienceManager", "Companion Ad Rendered");
        }
        ViewGroup viewGroup = this.f6869a.j;
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        FrameLayout parentView = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (parentView != null) {
            parentView.removeAllViews();
        }
        Bo bo = this.f6869a;
        bo.j = null;
        InterfaceC4439ed interfaceC4439ed = bo.h;
        if (interfaceC4439ed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaPlayer");
            interfaceC4439ed = null;
        }
        ((Te) interfaceC4439ed).a();
        if (parentView == null) {
            return null;
        }
        C4628l4 c4628l4 = this.b;
        c4628l4.getClass();
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (!Intrinsics.areEqual(c4628l4.i, C4658m4.f6567a)) {
            AbstractC4771q4 abstractC4771q4 = c4628l4.i;
            throw new C4571j4(!Intrinsics.areEqual(abstractC4771q4, C4686n4.f6589a) ? !Intrinsics.areEqual(abstractC4771q4, C4743p4.f6630a) ? Intrinsics.areEqual(abstractC4771q4, C4714o4.f6610a) ? "Companion ad failed to load" : "Companion ad view is not available" : "Companion ad is still loading" : "Companion ad has not started loading");
        }
        Z9 z92 = c4628l4.c;
        if (z92 != null) {
            z92.a("CompanionAdManager", "renderCompanionView");
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        parentView.addView(c4628l4.f, layoutParams);
        c4628l4.b();
        C5011yn c5011yn = c4628l4.g;
        if (c5011yn != null) {
            List listPlus = CollectionsKt.plus((Collection) c5011yn.b, (Iterable) c5011yn.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listPlus) {
                if (Intrinsics.areEqual(((C4949wf) obj2).b, "creativeView")) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C4949wf) it.next()).f6797a);
            }
            Map mapA = AbstractC4929vm.a(c4628l4.b.f6788a);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("CompanionAdRendered", mapA, EnumC4704nm.f6602a);
            AbstractC4772q5.a(c4628l4.d, c4628l4.f6544a, new C4965x4(arrayList2));
        }
        return Unit.INSTANCE;
    }
}
