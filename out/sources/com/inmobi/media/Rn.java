package com.inmobi.media;

import android.text.TextUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.vast.tags.VastAttributes;
import io.bidmachine.iab.vast.tags.VastTagName;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes13.dex */
public final class Rn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdConfig.VastVideoConfig f6147a;
    public final C5039zn b;
    public final Z9 c;
    public int d;
    public boolean e;
    public String f;
    public String g;
    public final ArrayList h;
    public final ArrayList i;
    public String j;
    public String k;
    public final ArrayList l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f6148n;

    public Rn(AdConfig.VastVideoConfig vastVideoConfig, C5039zn vastEventProcessor, Z9 z9) {
        Intrinsics.checkNotNullParameter(vastVideoConfig, "vastVideoConfig");
        Intrinsics.checkNotNullParameter(vastEventProcessor, "vastEventProcessor");
        this.f6147a = vastVideoConfig;
        this.b = vastEventProcessor;
        this.c = z9;
        this.f = "";
        this.g = "";
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = "";
        this.k = "";
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.f6148n = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Rn rn, XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) throws Fn {
        In in;
        String string;
        Ref.BooleanRef booleanRef;
        rn.getClass();
        if (continuationImpl instanceof In) {
            in = (In) continuationImpl;
            int i = in.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                in.d = i - Integer.MIN_VALUE;
            } else {
                in = new In(rn, continuationImpl);
            }
        }
        Object obj = in.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = in.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            try {
                string = xmlPullParser.getAttributeValue(null, "adType").toString();
            } catch (Exception unused) {
                string = "video";
            }
            if (!Intrinsics.areEqual(string, "video")) {
                throw new Fn((short) 1125);
            }
            Function1 jn = new Jn(rn, null, booleanRef2, xmlPullParser);
            in.f5947a = booleanRef2;
            in.d = 1;
            if (rn.a(xmlPullParser, "Ad", jn, in) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = in.f5947a;
            ResultKt.throwOnFailure(obj);
        }
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        throw new Fn((short) 1101);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Rn rn, XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) throws Fn {
        Mn mn;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        rn.getClass();
        if (continuationImpl instanceof Mn) {
            mn = (Mn) continuationImpl;
            int i = mn.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn.e = i - Integer.MIN_VALUE;
            } else {
                mn = new Mn(rn, continuationImpl);
            }
        }
        Object obj = mn.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mn.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
            Function1 nn = new Nn(xmlPullParser, rn, booleanRef4, booleanRef3, null);
            mn.f6038a = booleanRef3;
            mn.b = booleanRef4;
            mn.e = 1;
            if (rn.a(xmlPullParser, VastTagName.VAST, nn, mn) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef4;
            booleanRef2 = booleanRef3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = mn.b;
            booleanRef2 = mn.f6038a;
            ResultKt.throwOnFailure(obj);
        }
        if (booleanRef2.element) {
            return Unit.INSTANCE;
        }
        if (booleanRef.element) {
            throw new Fn((short) 1124);
        }
        throw new Fn((short) 1102);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(Rn rn, XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) throws Fn {
        Pn pn;
        Ref.BooleanRef booleanRef;
        rn.getClass();
        if (continuationImpl instanceof Pn) {
            pn = (Pn) continuationImpl;
            int i = pn.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pn.d = i - Integer.MIN_VALUE;
            } else {
                pn = new Pn(rn, continuationImpl);
            }
        }
        Object obj = pn.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pn.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int i3 = rn.d + 1;
            rn.d = i3;
            if (i3 > rn.f6147a.getMaxWrapperLimit()) {
                throw new Fn((short) 1107);
            }
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            Function1 qn = new Qn(rn, null, booleanRef2, xmlPullParser);
            pn.f6101a = booleanRef2;
            pn.d = 1;
            if (rn.a(xmlPullParser, "Wrapper", qn, pn) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = pn.f6101a;
            ResultKt.throwOnFailure(obj);
        }
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        throw new Fn((short) 1121);
    }

    public static final Unit d(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (Intrinsics.areEqual(name, "CompanionClickTracking")) {
            String strB = An.b(rn.v(xmlPullParser));
            if (!An.a(strB)) {
                strB = null;
            }
            C4949wf c4949wf = strB != null ? new C4949wf(strB, CampaignEx.JSON_NATIVE_VIDEO_CLICK) : null;
            if (c4949wf != null) {
                rn.m.add(c4949wf);
            }
        } else if (Intrinsics.areEqual(name, "TrackingEvents")) {
            rn.m.addAll(rn.o(xmlPullParser));
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), "Companion")) {
            rn.q(xmlPullParser);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (Intrinsics.areEqual(name, "TrackingEvents")) {
            rn.i.addAll(rn.o(xmlPullParser));
        } else if (Intrinsics.areEqual(name, "VideoClicks")) {
            rn.a(xmlPullParser, false);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public static void w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            return;
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public final void g(final XmlPullParser xmlPullParser) throws Fn {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        a(xmlPullParser, "InLine", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, booleanRef);
            }
        });
        if (!booleanRef.element) {
            throw new Fn((short) 1122);
        }
    }

    public final void i(final XmlPullParser xmlPullParser) {
        final Ref.IntRef intRef = new Ref.IntRef();
        a(xmlPullParser, "CompanionAds", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, intRef);
            }
        });
        if (this.f6148n.size() != 0) {
            if (this.e) {
                Z9 z9 = this.c;
                if (z9 != null) {
                    z9.a("VastParser", "VAST Companion Error: Format not supported");
                }
                Map mapA = AbstractC4929vm.a(this.b.f6868a);
                mapA.put("errorCode", (short) 1152);
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("VastParseEvent", mapA, EnumC4704nm.f6602a);
                return;
            }
            return;
        }
        if (this.e) {
            HashMap map = new HashMap();
            map.put("[ERRORCODE]", String.valueOf(604));
            map.put("[ADSERVINGID]", this.g);
            map.put("[UNIVERSALADID]", this.f);
            C5039zn.a(map, this.i, this.c);
            Map mapA2 = AbstractC4929vm.a(this.b.f6868a);
            mapA2.put("errorCode", (short) 1150);
            C4589jm c4589jm2 = C4589jm.f6516a;
            C4589jm.b("VastParseEvent", mapA2, EnumC4704nm.f6602a);
            return;
        }
        if (intRef.element > 0) {
            HashMap map2 = new HashMap();
            map2.put("[ERRORCODE]", String.valueOf(600));
            map2.put("[ADSERVINGID]", this.g);
            map2.put("[UNIVERSALADID]", this.f);
            C5039zn.a(map2, this.i, this.c);
            Map mapA3 = AbstractC4929vm.a(this.b.f6868a);
            mapA3.put("errorCode", (short) 1151);
            C4589jm c4589jm3 = C4589jm.f6516a;
            C4589jm.b("VastParseEvent", mapA3, EnumC4704nm.f6602a);
        }
    }

    public final boolean j(final XmlPullParser xmlPullParser) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        a(xmlPullParser, "Creative", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.b(xmlPullParser, this, booleanRef);
            }
        });
        return booleanRef.element;
    }

    public final void k(final XmlPullParser xmlPullParser) throws Fn {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        a(xmlPullParser, "Creatives", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, booleanRef, this, booleanRef2);
            }
        });
        if (!booleanRef.element) {
            throw new Fn((short) 1112);
        }
        if (!booleanRef2.element) {
            throw new Fn((short) 1111);
        }
    }

    public final void l(final XmlPullParser xmlPullParser) throws Fn {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        a(xmlPullParser, "Linear", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, booleanRef, booleanRef2);
            }
        });
        if (!booleanRef.element) {
            throw new Fn((short) 1116);
        }
        if (!booleanRef2.element) {
            throw new Fn((short) 1117);
        }
    }

    public final ArrayList m(final XmlPullParser xmlPullParser) throws Fn {
        final ArrayList arrayList = new ArrayList();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        a(xmlPullParser, "MediaFiles", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, booleanRef2, booleanRef, arrayList);
            }
        });
        if (!booleanRef2.element) {
            throw new Fn((short) 1118);
        }
        if (arrayList.isEmpty()) {
            throw new Fn((short) 1119);
        }
        if (booleanRef.element) {
            Map mapA = AbstractC4929vm.a(this.b.f6868a);
            mapA.put("errorCode", (short) 1153);
            C4589jm c4589jm = C4589jm.f6516a;
            C4589jm.b("VastParseEvent", mapA, EnumC4704nm.f6602a);
        }
        return arrayList;
    }

    public final int n(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            Z9 z9 = this.c;
            if (z9 == null) {
                return -1;
            }
            z9.b("VastParser", "Parsing failed.");
            return -1;
        } catch (XmlPullParserException unused2) {
            Z9 z92 = this.c;
            if (z92 == null) {
                return -1;
            }
            z92.b("VastParser", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
            return -1;
        }
    }

    public final ArrayList o(final XmlPullParser xmlPullParser) {
        final ArrayList arrayList = new ArrayList();
        a(xmlPullParser, "TrackingEvents", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, arrayList);
            }
        });
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(final XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, VastAttributes.VENDOR);
        if (attributeValue == null) {
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.b("VastParser", "VAST Schema Validation Error: Vendor not found");
                return;
            }
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final ArrayList arrayList = new ArrayList();
        a(xmlPullParser, VastTagName.VERIFICATION, new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, booleanRef, this, objectRef, objectRef2, arrayList);
            }
        });
        if (!booleanRef.element) {
            HashMap map = new HashMap();
            map.put("[REASON]", String.valueOf(2));
            map.put("[ADSERVINGID]", this.g);
            map.put("[UNIVERSALADID]", this.f);
            C5039zn.a(map, arrayList, this.c);
            return;
        }
        if (!An.a((String) objectRef.element)) {
            HashMap map2 = new HashMap();
            map2.put("[REASON]", String.valueOf(3));
            map2.put("[ADSERVINGID]", this.g);
            map2.put("[UNIVERSALADID]", this.f);
            C5039zn.a(map2, arrayList, this.c);
            return;
        }
        this.i.add(new Bg(attributeValue, (String) objectRef2.element, (String) objectRef.element));
        Z9 z92 = this.c;
        if (z92 != null) {
            z92.a("VastParser", "OMID ADVerification URL : " + objectRef.element);
        }
    }

    public final void q(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Companion", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.d(xmlPullParser, this);
            }
        });
    }

    public final void r(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "CompanionAds", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.e(xmlPullParser, this);
            }
        });
    }

    public final void s(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Creative", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.f(xmlPullParser, this);
            }
        });
    }

    public final void t(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Creatives", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.g(xmlPullParser, this);
            }
        });
    }

    public final void u(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "Linear", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.h(xmlPullParser, this);
            }
        });
    }

    public final String v(XmlPullParser xmlPullParser) {
        String text;
        int iN = n(xmlPullParser);
        if ((iN == 4 || iN == 5) && (text = xmlPullParser.getText()) != null && AbstractC4487g4.a(text)) {
            return text;
        }
        return null;
    }

    public final void f(XmlPullParser xmlPullParser) {
        String strB = An.b(v(xmlPullParser));
        if (strB.length() == 0) {
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.b("VastParser", "Vast Tracker Error: Impression");
                return;
            }
            return;
        }
        if (!An.a(strB)) {
            strB = null;
        }
        if (strB == null) {
            return;
        }
        this.i.add(new C4949wf(strB, "Impression"));
    }

    public final void e(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, VastTagName.EXTENSIONS, new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.c(xmlPullParser, this);
            }
        });
    }

    public static final Unit f(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (Intrinsics.areEqual(name, "Linear")) {
            rn.u(xmlPullParser);
        } else if (Intrinsics.areEqual(name, "CompanionAds")) {
            rn.r(xmlPullParser);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(final XmlPullParser xmlPullParser) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        a(xmlPullParser, "Companion", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this, arrayList, objectRef, arrayList2);
            }
        });
        if (arrayList.isEmpty()) {
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.b("VastParser", "VAST Companion Error: No Companion resources found");
                return;
            }
            return;
        }
        this.f6148n.add(new C5011yn(arrayList, arrayList2, this.m));
    }

    public final void d(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, VastTagName.EXTENSION, new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.b(xmlPullParser, this);
            }
        });
    }

    public static final Unit g(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), "Creative")) {
            rn.s(xmlPullParser);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit b(XmlPullParser xmlPullParser, Rn rn, Ref.BooleanRef booleanRef) throws XmlPullParserException, Fn, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            rn.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -2018804923) {
                if (iHashCode != 1150879268) {
                    if (iHashCode == 1539775849 && name.equals("UniversalAdId")) {
                        String strV = rn.v(xmlPullParser);
                        if (strV == null) {
                            strV = "";
                        }
                        rn.f = strV;
                    }
                } else if (name.equals("CompanionAds")) {
                    rn.i(xmlPullParser);
                }
            } else if (name.equals("Linear")) {
                booleanRef.element = true;
                rn.l(xmlPullParser);
            }
        }
        return Unit.INSTANCE;
    }

    public final C4949wf b(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "event");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "offset");
        String strB = An.b(v(xmlPullParser));
        if (!An.a(strB)) {
            return null;
        }
        if (Intrinsics.areEqual(attributeValue, "progress")) {
            if (attributeValue2 == null || attributeValue2.length() == 0) {
                return null;
            }
            if (!new Regex("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$").matches(attributeValue2) && !new Regex("^0?[0-9]%$|^100%$|^[1-9][0-9]%$").matches(attributeValue2)) {
                Z9 z9 = this.c;
                if (z9 != null) {
                    z9.b("VastParser", "VAST Schema Validation Error: " + attributeValue2 + " is not a valid offset");
                }
            } else {
                return new C4745p6(strB, attributeValue2);
            }
        } else {
            if (Sn.f6172a.contains(attributeValue)) {
                Intrinsics.checkNotNull(attributeValue);
                return new C4949wf(strB, attributeValue);
            }
            Z9 z92 = this.c;
            if (z92 != null) {
                z92.a("VastParser", "VAST Schema Validation Error: UnKnown Event: " + attributeValue);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.inmobi.media.Rn] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ArrayList urls, ContinuationImpl continuationImpl) throws Fn {
        Hn hn;
        if (continuationImpl instanceof Hn) {
            hn = (Hn) continuationImpl;
            int i = hn.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn.d = i - Integer.MIN_VALUE;
            } else {
                hn = new Hn(this, continuationImpl);
            }
        }
        Object obj = hn.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = hn.d;
        ?? r3 = 1;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                hn.f5923a = urls;
                hn.d = 1;
                urls = urls;
                if (a(str, hn) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = hn.f5923a;
                ResultKt.throwOnFailure(obj);
                urls = list;
            }
            r3 = this.f;
            return new Cn(r3, this.g, this.i, this.j, this.k, this.f6148n, this.l);
        } catch (Fn e) {
            short s = e.f5877a;
            Pair pair = TuplesKt.to("[ERRORCODE]", String.valueOf((s == 1100 || s == 1102) ? 303 : (s == 1101 || s == 1124 || s == 1125 || s == 1103 || s == 1120 || s == 1121 || s == 1123 || s == 1122 || s == 1112 || s == 1109 || s == 1115 || s == 1116 || s == 1117) ? 101 : s == 1104 ? 100 : (s == 1105 || s == 1106) ? 900 : s == 1107 ? 302 : (s == 1108 || s == 1114) ? 300 : s == 1111 ? 201 : s == 1113 ? 301 : s == 1118 ? 401 : s == 1119 ? 403 : 0));
            Pair pair2 = TuplesKt.to("[ADSERVINGID]", this.g);
            Pair pair3 = TuplesKt.to("[UNIVERSALADID]", this.f);
            Pair[] pairArr = new Pair[3];
            pairArr[0] = pair;
            pairArr[r3] = pair2;
            pairArr[2] = pair3;
            HashMap macros = MapsKt.hashMapOf(pairArr);
            short s2 = e.f5877a;
            if (s2 != 1102 && s2 != 1124) {
                C5039zn.a(macros, this.i, this.c);
            } else {
                C5039zn.a(macros, CollectionsKt.plus((Collection) this.h, (Iterable) this.i), this.c);
            }
            Z9 z9 = this.c;
            Intrinsics.checkNotNullParameter(macros, "macros");
            Intrinsics.checkNotNullParameter(urls, "urls");
            ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(urls, 10));
            for (String str2 : urls) {
                Intrinsics.checkNotNullParameter(str2, "<this>");
                Intrinsics.checkNotNullParameter(macros, "macros");
                String strReplace$default = str2;
                for (Map.Entry entry : macros.entrySet()) {
                    strReplace$default = StringsKt.replace$default(strReplace$default, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
                }
                arrayList.add(strReplace$default);
            }
            for (String url : arrayList) {
                X3 x3 = X3.f6258a;
                Sh priority = Sh.b;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(priority, "priority");
                Vh.a(priority, new O3(url, z9, null));
            }
            throw e;
        }
    }

    public static final Unit b(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), "AdVerifications")) {
            rn.c(xmlPullParser);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public final void c(final XmlPullParser xmlPullParser) {
        a(xmlPullParser, "AdVerifications", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, this);
            }
        });
    }

    public static final Unit c(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        String attributeValue;
        if (Intrinsics.areEqual(xmlPullParser.getName(), VastTagName.EXTENSION)) {
            try {
                attributeValue = xmlPullParser.getAttributeValue(null, "type");
            } catch (Exception unused) {
                attributeValue = "";
            }
            if (Intrinsics.areEqual(attributeValue, "AdVerifications")) {
                rn.d(xmlPullParser);
            }
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Fn {
        On on;
        if (continuationImpl instanceof On) {
            on = (On) continuationImpl;
            int i = on.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                on.c = i - Integer.MIN_VALUE;
            } else {
                on = new On(this, continuationImpl);
            }
        }
        Object obj = on.f6080a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = on.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (TextUtils.isEmpty(str)) {
                    Z9 z9 = this.c;
                    if (z9 != null) {
                        z9.b("VastParser", "VAST Schema validation error: Empty VastXML");
                    }
                    throw new Fn((short) 1100);
                }
                try {
                    XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                    Y5.f6284a.getClass();
                    if (!Y5.s()) {
                        xmlPullParserFactoryNewInstance.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                    }
                    XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                    xmlPullParserNewPullParser.setInput(new StringReader(str));
                    Intrinsics.checkNotNullExpressionValue(xmlPullParserNewPullParser, "apply(...)");
                    on.c = 1;
                    if (a(xmlPullParserNewPullParser, on) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (XmlPullParserException unused) {
                    Z9 z92 = this.c;
                    if (z92 != null) {
                        z92.b("VastParser", "VAST Schema validation error: (XmlPullParserException)");
                    }
                    throw new Fn((short) 1104);
                } catch (Exception unused2) {
                    Z9 z93 = this.c;
                    if (z93 != null) {
                        z93.b("VastParser", "VAST Schema validation error: (Exception)");
                    }
                    throw new Fn((short) 1105);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (Fn e) {
            Z9 z94 = this.c;
            if (z94 != null) {
                z94.b("VastParser", "VAST Schema validation error: " + ((int) e.f5877a));
            }
            throw e;
        } catch (Exception e2) {
            Z9 z95 = this.c;
            if (z95 != null) {
                String string = Arrays.toString(e2.getStackTrace());
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                z95.b("VastParser", "VAST Schema validation error: (Exception) " + string);
            }
            throw new Fn((short) 1106);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(XmlPullParser xmlPullParser, ContinuationImpl continuationImpl) throws Fn {
        Kn kn;
        Ref.BooleanRef booleanRef;
        if (continuationImpl instanceof Kn) {
            kn = (Kn) continuationImpl;
            int i = kn.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn.d = i - Integer.MIN_VALUE;
            } else {
                kn = new Kn(this, continuationImpl);
            }
        }
        Object obj = kn.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = kn.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            Function1 ln = new Ln(this, null, booleanRef2, xmlPullParser);
            kn.f5992a = booleanRef2;
            kn.d = 1;
            if (a(xmlPullParser, VastTagName.VAST, ln, kn) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = kn.f5992a;
            ResultKt.throwOnFailure(obj);
        }
        if (booleanRef.element) {
            return Unit.INSTANCE;
        }
        throw new Fn((short) 1103);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, Ref.BooleanRef booleanRef) throws XmlPullParserException, Fn, IOException {
        String name = xmlPullParser.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -2077435339:
                    if (name.equals("AdVerifications")) {
                        rn.c(xmlPullParser);
                    } else {
                        rn.getClass();
                        w(xmlPullParser);
                    }
                    break;
                case -1692490108:
                    if (name.equals("Creatives")) {
                        booleanRef.element = true;
                        rn.k(xmlPullParser);
                        break;
                    }
                    break;
                case -1499090620:
                    if (name.equals("AdServingId")) {
                        String strV = rn.v(xmlPullParser);
                        if (strV == null) {
                            strV = "";
                        }
                        rn.g = strV;
                        break;
                    }
                    break;
                case 67232232:
                    if (name.equals("Error")) {
                        C4949wf c4949wfA = rn.a("error", xmlPullParser);
                        if (c4949wfA != null) {
                            rn.i.add(c4949wfA);
                        }
                        break;
                    }
                    break;
                case 184043572:
                    if (name.equals(VastTagName.EXTENSIONS)) {
                        rn.e(xmlPullParser);
                        break;
                    }
                    break;
                case 2114088489:
                    if (name.equals("Impression")) {
                        rn.f(xmlPullParser);
                        break;
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(XmlPullParser xmlPullParser, Ref.BooleanRef booleanRef, Rn rn, Ref.BooleanRef booleanRef2) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), "Creative")) {
            booleanRef.element = true;
            if (rn.j(xmlPullParser)) {
                booleanRef2.element = true;
            }
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            rn.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -2049897434) {
                if (iHashCode != -1927368268) {
                    if (iHashCode != -385055469) {
                        if (iHashCode == 611554000 && name.equals("TrackingEvents")) {
                            rn.i.addAll(rn.o(xmlPullParser));
                        }
                    } else if (name.equals("MediaFiles")) {
                        booleanRef2.element = true;
                        rn.l.addAll(rn.m(xmlPullParser));
                    }
                } else if (name.equals("Duration")) {
                    rn.k = rn.a(xmlPullParser);
                    booleanRef.element = true;
                }
            } else if (name.equals("VideoClicks")) {
                rn.a(xmlPullParser, true);
            }
        }
        return Unit.INSTANCE;
    }

    public final String a(XmlPullParser xmlPullParser) throws Fn {
        String strV = v(xmlPullParser);
        if (strV != null) {
            if (TextUtils.isEmpty(strV) ? false : new Regex("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$").matches(strV)) {
                return strV;
            }
        }
        Z9 z9 = this.c;
        if (z9 != null) {
            z9.b("VastParser", "VAST Schema Validation Error: Invalid Duration " + xmlPullParser.getEventType());
        }
        throw new Fn((short) 1115);
    }

    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, Ref.IntRef intRef) throws XmlPullParserException, IOException {
        int i;
        if (!Intrinsics.areEqual(xmlPullParser.getName(), "Companion")) {
            rn.getClass();
            w(xmlPullParser);
            return Unit.INSTANCE;
        }
        intRef.element++;
        int i2 = 0;
        try {
            String attributeValue = xmlPullParser.getAttributeValue(null, "width");
            Intrinsics.checkNotNullExpressionValue(attributeValue, "getAttributeValue(...)");
            i = Integer.parseInt(attributeValue);
        } catch (Exception unused) {
            Z9 z9 = rn.c;
            if (z9 != null) {
                z9.b("VastParser", "Invalid width encountered for a companion and ignoring that.");
            }
            i = 0;
        }
        try {
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "height");
            Intrinsics.checkNotNullExpressionValue(attributeValue2, "getAttributeValue(...)");
            i2 = Integer.parseInt(attributeValue2);
        } catch (Exception unused2) {
            Z9 z92 = rn.c;
            if (z92 != null) {
                z92.b("VastParser", "Invalid height encountered for a companion and ignoring that.");
            }
        }
        if (i > 0 && i2 > 0) {
            rn.h(xmlPullParser);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, List list, Ref.ObjectRef objectRef, List list2) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            rn.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != -348198615) {
                if (iHashCode != 611554000) {
                    if (iHashCode != 676623548) {
                        if (iHashCode == 1877773523 && name.equals("CompanionClickTracking")) {
                            String strB = An.b(rn.v(xmlPullParser));
                            if (!An.a(strB)) {
                                strB = null;
                            }
                            C4949wf c4949wf = strB != null ? new C4949wf(strB, CampaignEx.JSON_NATIVE_VIDEO_CLICK) : null;
                            if (c4949wf != null) {
                                list2.add(c4949wf);
                            }
                        }
                    } else if (name.equals("StaticResource")) {
                        rn.a(xmlPullParser, list);
                    }
                } else if (name.equals("TrackingEvents")) {
                    list2.addAll(rn.o(xmlPullParser));
                }
            } else if (name.equals("CompanionClickThrough")) {
                ?? B = An.b(rn.v(xmlPullParser));
                if (An.a(B)) {
                    objectRef.element = B;
                } else {
                    Z9 z9 = rn.c;
                    if (z9 != null) {
                        z9.b("VastParser", "Invalid ClickThrough URL: " + xmlPullParser.getText());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void a(XmlPullParser xmlPullParser, List list) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "creativeType");
        String strB = An.b(v(xmlPullParser));
        if (!An.a(strB)) {
            Z9 z9 = this.c;
            if (z9 != null) {
                z9.a("VastParser", "VAST Companion Error: StaticResource URL is null or empty");
                return;
            }
            return;
        }
        if (attributeValue == null || StringsKt.isBlank(attributeValue)) {
            return;
        }
        List<String> allowedCompanionType = this.f6147a.getAllowedCompanionType();
        if (!(allowedCompanionType instanceof Collection) || !allowedCompanionType.isEmpty()) {
            Iterator<T> it = allowedCompanionType.iterator();
            while (it.hasNext()) {
                if (StringsKt.equals((String) it.next(), attributeValue, true)) {
                    list.add(new Xj(strB));
                    return;
                }
            }
        }
        Z9 z92 = this.c;
        if (z92 != null) {
            z92.a("VastParser", "VAST Companion Error: Format not supported - " + attributeValue);
        }
        this.e = true;
    }

    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, List list) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), "Tracking")) {
            C4949wf c4949wfB = rn.b(xmlPullParser);
            if (c4949wfB != null) {
                list.add(c4949wfB);
            }
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public final void a(final XmlPullParser xmlPullParser, final boolean z) {
        a(xmlPullParser, "VideoClicks", new Function0() { // from class: com.inmobi.media.Rn$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Rn.a(xmlPullParser, z, this);
            }
        });
    }

    public static final Unit a(XmlPullParser xmlPullParser, boolean z, Rn rn) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (Intrinsics.areEqual(name, "ClickThrough")) {
            if (z) {
                String strB = An.b(rn.v(xmlPullParser));
                if (An.a(strB)) {
                    rn.j = strB;
                }
            }
        } else if (Intrinsics.areEqual(name, "ClickTracking")) {
            C4949wf c4949wfA = rn.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, xmlPullParser);
            if (c4949wfA != null) {
                rn.i.add(c4949wfA);
            }
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    public final boolean a(int i, int i2, String str, String str2, int i3) {
        if (An.a(str) && i > 0 && i2 > 0) {
            if (this.f6147a.getBitRate().getBitrate_mandatory() && i3 <= 0) {
                Z9 z9 = this.c;
                if (z9 != null) {
                    z9.b("VastParser", "VAST Schema Validation Error: Bitrate not found or invalid - " + i3);
                }
                return false;
            }
            if (StringsKt.equals(str2, "Progressive", true)) {
                return true;
            }
            Z9 z92 = this.c;
            if (z92 != null) {
                z92.b("VastParser", "VAST Schema Validation Error: Delivery type NULL or invalid - " + str2);
            }
            return false;
        }
        Z9 z93 = this.c;
        if (z93 != null) {
            z93.b("VastParser", "VAST Schema Validation Error: Invalid Media - " + str + ServerSentEventKt.SPACE + i + ", " + i2);
        }
        return false;
    }

    public static final Unit a(XmlPullParser xmlPullParser, Rn rn, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, List list) throws XmlPullParserException, IOException {
        int i;
        int i2;
        if (!Intrinsics.areEqual(xmlPullParser.getName(), "MediaFile")) {
            rn.getClass();
            w(xmlPullParser);
            return Unit.INSTANCE;
        }
        booleanRef.element = true;
        String attributeValue = xmlPullParser.getAttributeValue(null, VastAttributes.DELIVERY);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "type");
        int i3 = 0;
        try {
            String attributeValue3 = xmlPullParser.getAttributeValue(null, VastAttributes.BITRATE);
            Intrinsics.checkNotNullExpressionValue(attributeValue3, "getAttributeValue(...)");
            i = Integer.parseInt(attributeValue3);
        } catch (Exception unused) {
            Z9 z9 = rn.c;
            if (z9 != null) {
                z9.b("VastParser", "Invalid Value for BitRate.");
            }
            i = 0;
        }
        try {
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "width");
            Intrinsics.checkNotNullExpressionValue(attributeValue4, "getAttributeValue(...)");
            i2 = Integer.parseInt(attributeValue4);
        } catch (Exception unused2) {
            Z9 z92 = rn.c;
            if (z92 != null) {
                z92.b("VastParser", "Invalid Value for Media Width.");
            }
            i2 = 0;
        }
        try {
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "height");
            Intrinsics.checkNotNullExpressionValue(attributeValue5, "getAttributeValue(...)");
            i3 = Integer.parseInt(attributeValue5);
        } catch (Exception unused3) {
            Z9 z93 = rn.c;
            if (z93 != null) {
                z93.b("VastParser", "Invalid Value for Media Height.");
            }
        }
        int i4 = i3;
        String strB = An.b(rn.v(xmlPullParser));
        if (!rn.a(i2, i4, strB, attributeValue, i)) {
            return Unit.INSTANCE;
        }
        if (attributeValue2 != null) {
            List<String> allowedContentType = rn.f6147a.getAllowedContentType();
            if (!(allowedContentType instanceof Collection) || !allowedContentType.isEmpty()) {
                Iterator<T> it = allowedContentType.iterator();
                while (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), attributeValue2, true)) {
                        Intrinsics.checkNotNull(attributeValue);
                        Intrinsics.checkNotNull(attributeValue2);
                        list.add(new Bn(i2, i4, strB, attributeValue, attributeValue2, i));
                        return Unit.INSTANCE;
                    }
                }
            }
        }
        Z9 z94 = rn.c;
        if (z94 != null) {
            z94.b("VastParser", "VAST Schema Validation Error: Media type Invalid - " + attributeValue2);
        }
        if (AbstractC4487g4.a(attributeValue2)) {
            booleanRef2.element = true;
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(XmlPullParser xmlPullParser, Rn rn) throws XmlPullParserException, IOException {
        if (Intrinsics.areEqual(xmlPullParser.getName(), VastTagName.VERIFICATION)) {
            rn.p(xmlPullParser);
        } else {
            rn.getClass();
            w(xmlPullParser);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit a(XmlPullParser xmlPullParser, Ref.BooleanRef booleanRef, Rn rn, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, List list) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name == null) {
            rn.getClass();
            w(xmlPullParser);
        } else {
            int iHashCode = name.hashCode();
            if (iHashCode != 611554000) {
                if (iHashCode != 1561251035) {
                    if (iHashCode == 1749252741 && name.equals(VastTagName.VERIFICATION_PARAMETERS)) {
                        objectRef2.element = An.b(rn.v(xmlPullParser));
                    }
                } else if (name.equals(VastTagName.JAVA_SCRIPT_RESOURCE)) {
                    if (booleanRef.element) {
                        rn.getClass();
                        w(xmlPullParser);
                        return Unit.INSTANCE;
                    }
                    String attributeValue = xmlPullParser.getAttributeValue(null, VastAttributes.API_FRAMEWORK);
                    if (attributeValue != null && StringsKt.startsWith$default(attributeValue, CampaignEx.KEY_OMID, false, 2, (Object) null)) {
                        booleanRef.element = true;
                        objectRef.element = An.b(rn.v(xmlPullParser));
                    }
                }
            } else if (name.equals("TrackingEvents")) {
                list.addAll(rn.o(xmlPullParser));
            }
        }
        return Unit.INSTANCE;
    }

    public final C4949wf a(String str, XmlPullParser xmlPullParser) {
        String strB = An.b(v(xmlPullParser));
        if (!An.a(strB)) {
            Z9 z9 = this.c;
            if (z9 == null) {
                return null;
            }
            z9.b("VastParser", "Vast Tracker Error: " + str + ServerSentEventKt.SPACE + strB);
            return null;
        }
        return new C4949wf(strB, str);
    }

    public final void a(XmlPullParser xmlPullParser, String str, Function0 function0) {
        n(xmlPullParser);
        while (xmlPullParser.getEventType() != 1) {
            if (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), str) && xmlPullParser.getEventType() == 3) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                function0.invoke();
            }
            n(xmlPullParser);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0066 -> B:31:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0074 -> B:31:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(XmlPullParser xmlPullParser, String str, Function1 function1, ContinuationImpl continuationImpl) {
        Gn gn;
        if (continuationImpl instanceof Gn) {
            gn = (Gn) continuationImpl;
            int i = gn.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                gn.f = i - Integer.MIN_VALUE;
            } else {
                gn = new Gn(this, continuationImpl);
            }
        }
        Object obj = gn.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gn.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            n(xmlPullParser);
            if (xmlPullParser.getEventType() == 1) {
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Function1 function12 = gn.c;
        str = gn.b;
        XmlPullParser xmlPullParser2 = gn.f5899a;
        ResultKt.throwOnFailure(obj);
        function1 = function12;
        xmlPullParser = xmlPullParser2;
        n(xmlPullParser);
        if (xmlPullParser.getEventType() == 1 || (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), str) && xmlPullParser.getEventType() == 3)) {
            return Unit.INSTANCE;
        }
        if (xmlPullParser.getEventType() == 2) {
            gn.f5899a = xmlPullParser;
            gn.b = str;
            gn.c = function1;
            gn.f = 1;
            if (function1.invoke(gn) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        n(xmlPullParser);
        if (xmlPullParser.getEventType() == 1) {
            if (xmlPullParser.getEventType() == 2) {
            }
            n(xmlPullParser);
            if (xmlPullParser.getEventType() == 1) {
            }
        }
        return Unit.INSTANCE;
    }
}
