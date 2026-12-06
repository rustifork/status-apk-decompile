package io.bidmachine.internal;

import io.bidmachine.models.DataRestrictions;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6225u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10839a;
    private final y b;
    private A c;
    private final C6224t d;
    private final List e;
    private final w f;
    private final DataRestrictions g;
    private final v h;

    public C6225u(String sessionId, y privacyRestrictionMode, A publisherPrivacySettings, C6224t platformPrivacySettings, List restrictionKindList, w privacyGroupRestrictions, DataRestrictions dataRestrictions, v privacyDataMasker) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(privacyRestrictionMode, "privacyRestrictionMode");
        Intrinsics.checkNotNullParameter(publisherPrivacySettings, "publisherPrivacySettings");
        Intrinsics.checkNotNullParameter(platformPrivacySettings, "platformPrivacySettings");
        Intrinsics.checkNotNullParameter(restrictionKindList, "restrictionKindList");
        Intrinsics.checkNotNullParameter(privacyGroupRestrictions, "privacyGroupRestrictions");
        Intrinsics.checkNotNullParameter(dataRestrictions, "dataRestrictions");
        Intrinsics.checkNotNullParameter(privacyDataMasker, "privacyDataMasker");
        this.f10839a = sessionId;
        this.b = privacyRestrictionMode;
        this.c = publisherPrivacySettings;
        this.d = platformPrivacySettings;
        this.e = restrictionKindList;
        this.f = privacyGroupRestrictions;
        this.g = dataRestrictions;
        this.h = privacyDataMasker;
    }

    public final DataRestrictions a() {
        return this.g;
    }

    public final C6224t b() {
        return this.d;
    }

    public final v c() {
        return this.h;
    }

    public final w d() {
        return this.f;
    }

    public final y e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6225u)) {
            return false;
        }
        C6225u c6225u = (C6225u) obj;
        return Intrinsics.areEqual(this.f10839a, c6225u.f10839a) && this.b == c6225u.b && Intrinsics.areEqual(this.c, c6225u.c) && Intrinsics.areEqual(this.d, c6225u.d) && Intrinsics.areEqual(this.e, c6225u.e) && Intrinsics.areEqual(this.f, c6225u.f) && Intrinsics.areEqual(this.g, c6225u.g) && Intrinsics.areEqual(this.h, c6225u.h);
    }

    public final A f() {
        return this.c;
    }

    public final List g() {
        return this.e;
    }

    public final String h() {
        return this.f10839a;
    }

    public int hashCode() {
        return (((((((((((((this.f10839a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return super.toString();
    }
}
