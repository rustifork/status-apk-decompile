package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4961x0 implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6808a;
    public final String b;
    public Map c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public boolean l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Set f6807n = SetsKt.setOf((Object[]) new String[]{"c_applovin", "c_applovincustom"});
    public static final Parcelable.Creator<C4961x0> CREATOR = new C4934w0();

    public C4961x0(long j, String str, String str2, String str3) {
        this.h = "";
        this.i = "";
        this.k = "activity";
        this.f6808a = j;
        this.e = str2;
        this.b = str;
        this.f = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4961x0)) {
            return false;
        }
        C4961x0 c4961x0 = (C4961x0) obj;
        return this.f6808a == c4961x0.f6808a && Intrinsics.areEqual(this.k, c4961x0.k) && Intrinsics.areEqual(this.b, c4961x0.b) && Intrinsics.areEqual(this.e, c4961x0.e);
    }

    public final int hashCode() {
        long j = this.f6808a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.e;
        return this.k.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 30);
    }

    public final String toString() {
        return String.valueOf(this.f6808a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f6808a);
        dest.writeString(this.k);
        dest.writeString(this.e);
    }

    public C4961x0(Parcel parcel) {
        this.h = "";
        this.i = "";
        String str = "activity";
        this.k = "activity";
        this.f6808a = parcel.readLong();
        String string = parcel.readString();
        if (string != null && !Intrinsics.areEqual(string, "activity") && Intrinsics.areEqual(string, "others")) {
            str = "others";
        }
        this.k = str;
        this.e = parcel.readString();
    }
}
