package com.inmobi.media;

import android.content.ContentValues;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
public final class Fh extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5872a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Gh d;
    public final /* synthetic */ Vg e;
    public final /* synthetic */ Ref.ObjectRef f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fh(Gh gh, Vg vg, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.d = gh;
        this.e = vg;
        this.f = objectRef;
    }

    public static final String a(String str) {
        return "SELECT * FROM pings WHERE priority=\"" + str + "\" ORDER BY time_created ASC LIMIT 1";
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Fh fh = new Fh(this.d, this.e, this.f, continuation);
        fh.c = obj;
        return fh;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Fh) create((S9) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        if (r12 == r0) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.inmobi.media.Wa] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, com.inmobi.media.Ya] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        S9 s9;
        Function1 function1;
        ContentValues contentValues;
        Vg vgA;
        S9 s92;
        ContentValues contentValuesA;
        Vg vg;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            s9 = (S9) this.c;
            Gh gh = this.d;
            String str = this.e.b;
            this.c = s9;
            this.b = 1;
            obj = gh.b(str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                Function1 function12 = (Function1) this.f5872a;
                S9 s93 = (S9) this.c;
                ResultKt.throwOnFailure(obj);
                function1 = function12;
                s9 = s93;
                contentValues = (ContentValues) CollectionsKt.firstOrNull((List) obj);
                if (contentValues == null) {
                    vgA = Hh.a(contentValues);
                    s92 = s9;
                    if (vgA != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(this.e.e, "high")) {
                    String str2 = (String) function1.invoke("high");
                    this.c = s9;
                    this.f5872a = null;
                    this.b = 3;
                    s9.getClass();
                    obj = s9.a(new O9(s9, str2, null), this);
                }
                s92 = s9;
                vgA = null;
                if (vgA != null) {
                }
                return Unit.INSTANCE;
            }
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vg = (Vg) this.c;
                    ResultKt.throwOnFailure(obj);
                    this.f.element = new Ya(this.e, vg);
                    return Unit.INSTANCE;
                }
                Vg vg2 = (Vg) this.f5872a;
                s92 = (S9) this.c;
                ResultKt.throwOnFailure(obj);
                vgA = vg2;
                contentValuesA = Hh.a(this.e);
                this.c = vgA;
                this.f5872a = null;
                this.b = 5;
                if (s92.a("pings", contentValuesA, 4, this) != coroutine_suspended) {
                    vg = vgA;
                    this.f.element = new Ya(this.e, vg);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            s9 = (S9) this.c;
            ResultKt.throwOnFailure(obj);
            ContentValues contentValues2 = (ContentValues) CollectionsKt.firstOrNull((List) obj);
            if (contentValues2 != null) {
                vgA = Hh.a(contentValues2);
                s92 = s9;
                if (vgA != null) {
                    String[] strArr = {vgA.b};
                    this.c = s92;
                    this.f5872a = vgA;
                    this.b = 4;
                    if (s92.a("pings", "id=?", strArr, this) != coroutine_suspended) {
                        contentValuesA = Hh.a(this.e);
                        this.c = vgA;
                        this.f5872a = null;
                        this.b = 5;
                        if (s92.a("pings", contentValuesA, 4, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            s92 = s9;
            vgA = null;
            if (vgA != null) {
            }
            return Unit.INSTANCE;
        }
        s9 = (S9) this.c;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f.element = new Wa(this.e);
            return Unit.INSTANCE;
        }
        Function1 function13 = new Function1() { // from class: com.inmobi.media.Fh$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Fh.a((String) obj2);
            }
        };
        String str3 = (String) function13.invoke("normal");
        this.c = s9;
        this.f5872a = function13;
        this.b = 2;
        s9.getClass();
        Object objA = s9.a(new O9(s9, str3, null), this);
        if (objA != coroutine_suspended) {
            function1 = function13;
            obj = objA;
            contentValues = (ContentValues) CollectionsKt.firstOrNull((List) obj);
            if (contentValues == null) {
            }
        }
        return coroutine_suspended;
    }
}
