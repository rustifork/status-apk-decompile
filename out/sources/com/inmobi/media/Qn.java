package com.inmobi.media;

import io.bidmachine.iab.vast.tags.VastTagName;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes13.dex */
public final class Qn extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6124a;
    public final /* synthetic */ XmlPullParser b;
    public final /* synthetic */ Rn c;
    public final /* synthetic */ Ref.BooleanRef d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qn(Rn rn, Continuation continuation, Ref.BooleanRef booleanRef, XmlPullParser xmlPullParser) {
        super(1, continuation);
        this.b = xmlPullParser;
        this.c = rn;
        this.d = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new Qn(this.c, continuation, this.d, this.b);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((Qn) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
    
        if (r1.a((java.lang.String) r5, r4) != r0) goto L55;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws XmlPullParserException, Fn, IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6124a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String name = this.b.getName();
            if (name != null) {
                switch (name.hashCode()) {
                    case -2077435339:
                        if (!name.equals("AdVerifications")) {
                            Rn rn = this.c;
                            XmlPullParser xmlPullParser = this.b;
                            rn.getClass();
                            Rn.w(xmlPullParser);
                        } else {
                            this.c.c(this.b);
                        }
                        break;
                    case -1692490108:
                        if (name.equals("Creatives")) {
                            this.c.t(this.b);
                            break;
                        }
                        break;
                    case -587420703:
                        if (name.equals("VASTAdTagURI")) {
                            this.d.element = true;
                            Rn rn2 = this.c;
                            XmlPullParser xmlPullParser2 = this.b;
                            this.f6124a = 1;
                            if (rn2.n(xmlPullParser2) != 4) {
                                throw new Fn((short) 1109);
                            }
                            String strB = An.b(xmlPullParser2.getText());
                            if (strB.length() == 0) {
                                throw new Fn((short) 1108);
                            }
                            obj = En.f5851a.a(strB, this);
                            if (obj != coroutine_suspended) {
                                Rn rn3 = this.c;
                                this.f6124a = 2;
                                break;
                            }
                            return coroutine_suspended;
                        }
                        Rn rn4 = this.c;
                        XmlPullParser xmlPullParser3 = this.b;
                        rn4.getClass();
                        Rn.w(xmlPullParser3);
                        break;
                    case 67232232:
                        if (name.equals("Error")) {
                            C4949wf c4949wfA = this.c.a("error", this.b);
                            if (c4949wfA != null) {
                                this.c.i.add(c4949wfA);
                            }
                            break;
                        }
                        break;
                    case 184043572:
                        if (name.equals(VastTagName.EXTENSIONS)) {
                            this.c.e(this.b);
                            break;
                        }
                        break;
                    case 2114088489:
                        if (name.equals("Impression")) {
                            this.c.f(this.b);
                            break;
                        }
                        break;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Rn rn32 = this.c;
        this.f6124a = 2;
    }
}
