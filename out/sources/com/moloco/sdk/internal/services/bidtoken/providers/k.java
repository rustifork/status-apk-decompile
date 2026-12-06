package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.services.AbstractC5127c;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class k {
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8966a;
    public final MolocoPrivacy.PrivacySettings b;
    public final r c;
    public final d d;
    public final t e;
    public final h f;
    public final AbstractC5127c g;
    public final n h;
    public final f i;
    public final a j;
    public final p k;
    public final x l;

    public k(boolean z, MolocoPrivacy.PrivacySettings privacySettings, r memoryInfo, d appDirInfo, t networkInfoSignal, h batteryInfoSignal, AbstractC5127c adDataSignal, n deviceSignal, f audioSignal, a accessibilitySignal, p ilrdSignal, x testConfigSignal) {
        Intrinsics.checkNotNullParameter(privacySettings, "privacySettings");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Intrinsics.checkNotNullParameter(appDirInfo, "appDirInfo");
        Intrinsics.checkNotNullParameter(networkInfoSignal, "networkInfoSignal");
        Intrinsics.checkNotNullParameter(batteryInfoSignal, "batteryInfoSignal");
        Intrinsics.checkNotNullParameter(adDataSignal, "adDataSignal");
        Intrinsics.checkNotNullParameter(deviceSignal, "deviceSignal");
        Intrinsics.checkNotNullParameter(audioSignal, "audioSignal");
        Intrinsics.checkNotNullParameter(accessibilitySignal, "accessibilitySignal");
        Intrinsics.checkNotNullParameter(ilrdSignal, "ilrdSignal");
        Intrinsics.checkNotNullParameter(testConfigSignal, "testConfigSignal");
        this.f8966a = z;
        this.b = privacySettings;
        this.c = memoryInfo;
        this.d = appDirInfo;
        this.e = networkInfoSignal;
        this.f = batteryInfoSignal;
        this.g = adDataSignal;
        this.h = deviceSignal;
        this.i = audioSignal;
        this.j = accessibilitySignal;
        this.k = ilrdSignal;
        this.l = testConfigSignal;
    }

    public final boolean a() {
        return this.f8966a;
    }

    public final a b() {
        return this.j;
    }

    public final p c() {
        return this.k;
    }

    public final x d() {
        return this.l;
    }

    public final MolocoPrivacy.PrivacySettings e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f8966a == kVar.f8966a && Intrinsics.areEqual(this.b, kVar.b) && Intrinsics.areEqual(this.c, kVar.c) && Intrinsics.areEqual(this.d, kVar.d) && Intrinsics.areEqual(this.e, kVar.e) && Intrinsics.areEqual(this.f, kVar.f) && Intrinsics.areEqual(this.g, kVar.g) && Intrinsics.areEqual(this.h, kVar.h) && Intrinsics.areEqual(this.i, kVar.i) && Intrinsics.areEqual(this.j, kVar.j) && Intrinsics.areEqual(this.k, kVar.k) && Intrinsics.areEqual(this.l, kVar.l);
    }

    public final r f() {
        return this.c;
    }

    public final d g() {
        return this.d;
    }

    public final t h() {
        return this.e;
    }

    public int hashCode() {
        return (((((((((((((((((((((Boolean.hashCode(this.f8966a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    public final h i() {
        return this.f;
    }

    public final AbstractC5127c j() {
        return this.g;
    }

    public final n k() {
        return this.h;
    }

    public final f l() {
        return this.i;
    }

    public final a m() {
        return this.j;
    }

    public final AbstractC5127c n() {
        return this.g;
    }

    public final d o() {
        return this.d;
    }

    public final f p() {
        return this.i;
    }

    public final h q() {
        return this.f;
    }

    public final n r() {
        return this.h;
    }

    public final p s() {
        return this.k;
    }

    public final r t() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientSignals(sdkInitialized=");
        sb.append(this.f8966a).append(", privacySettings=").append(this.b).append(", memoryInfo=").append(this.c).append(", appDirInfo=").append(this.d).append(", networkInfoSignal=").append(this.e).append(", batteryInfoSignal=").append(this.f).append(", adDataSignal=").append(this.g).append(", deviceSignal=").append(this.h).append(", audioSignal=").append(this.i).append(", accessibilitySignal=").append(this.j).append(", ilrdSignal=").append(this.k).append(", testConfigSignal=");
        sb.append(this.l).append(')');
        return sb.toString();
    }

    public final t u() {
        return this.e;
    }

    public final MolocoPrivacy.PrivacySettings v() {
        return this.b;
    }

    public final boolean w() {
        return this.f8966a;
    }

    public final x x() {
        return this.l;
    }

    public final k a(boolean z, MolocoPrivacy.PrivacySettings privacySettings, r memoryInfo, d appDirInfo, t networkInfoSignal, h batteryInfoSignal, AbstractC5127c adDataSignal, n deviceSignal, f audioSignal, a accessibilitySignal, p ilrdSignal, x testConfigSignal) {
        Intrinsics.checkNotNullParameter(privacySettings, "privacySettings");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Intrinsics.checkNotNullParameter(appDirInfo, "appDirInfo");
        Intrinsics.checkNotNullParameter(networkInfoSignal, "networkInfoSignal");
        Intrinsics.checkNotNullParameter(batteryInfoSignal, "batteryInfoSignal");
        Intrinsics.checkNotNullParameter(adDataSignal, "adDataSignal");
        Intrinsics.checkNotNullParameter(deviceSignal, "deviceSignal");
        Intrinsics.checkNotNullParameter(audioSignal, "audioSignal");
        Intrinsics.checkNotNullParameter(accessibilitySignal, "accessibilitySignal");
        Intrinsics.checkNotNullParameter(ilrdSignal, "ilrdSignal");
        Intrinsics.checkNotNullParameter(testConfigSignal, "testConfigSignal");
        return new k(z, privacySettings, memoryInfo, appDirInfo, networkInfoSignal, batteryInfoSignal, adDataSignal, deviceSignal, audioSignal, accessibilitySignal, ilrdSignal, testConfigSignal);
    }

    public static /* synthetic */ k a(k kVar, boolean z, MolocoPrivacy.PrivacySettings privacySettings, r rVar, d dVar, t tVar, h hVar, AbstractC5127c abstractC5127c, n nVar, f fVar, a aVar, p pVar, x xVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = kVar.f8966a;
        }
        if ((i & 2) != 0) {
            privacySettings = kVar.b;
        }
        if ((i & 4) != 0) {
            rVar = kVar.c;
        }
        if ((i & 8) != 0) {
            dVar = kVar.d;
        }
        if ((i & 16) != 0) {
            tVar = kVar.e;
        }
        if ((i & 32) != 0) {
            hVar = kVar.f;
        }
        if ((i & 64) != 0) {
            abstractC5127c = kVar.g;
        }
        if ((i & 128) != 0) {
            nVar = kVar.h;
        }
        if ((i & 256) != 0) {
            fVar = kVar.i;
        }
        if ((i & 512) != 0) {
            aVar = kVar.j;
        }
        if ((i & 1024) != 0) {
            pVar = kVar.k;
        }
        if ((i & 2048) != 0) {
            xVar = kVar.l;
        }
        p pVar2 = pVar;
        x xVar2 = xVar;
        f fVar2 = fVar;
        a aVar2 = aVar;
        AbstractC5127c abstractC5127c2 = abstractC5127c;
        n nVar2 = nVar;
        t tVar2 = tVar;
        h hVar2 = hVar;
        return kVar.a(z, privacySettings, rVar, dVar, tVar2, hVar2, abstractC5127c2, nVar2, fVar2, aVar2, pVar2, xVar2);
    }
}
