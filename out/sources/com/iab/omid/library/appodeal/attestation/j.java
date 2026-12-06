package com.iab.omid.library.appodeal.attestation;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes13.dex */
public class j implements k {
    private static volatile j d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Boolean f5552a;
    private volatile Boolean b;
    private final Context c;

    private j(Context context) {
        this.c = context;
        c();
    }

    public static j a(Context context) {
        if (d == null) {
            synchronized (j.class) {
                if (d == null) {
                    d = new j(context);
                }
            }
        }
        return d;
    }

    @Override // com.iab.omid.library.appodeal.attestation.k
    public boolean a() {
        return c();
    }

    public boolean b() {
        boolean zBooleanValue;
        if (this.b != null) {
            return this.b.booleanValue();
        }
        synchronized (this) {
            if (this.b == null) {
                if (c()) {
                    try {
                        try {
                            PackageManager packageManager = this.c.getPackageManager();
                            if (packageManager == null) {
                                com.iab.omid.library.appodeal.utils.d.b("PackageManager is null when checking attestation capability");
                                this.b = Boolean.FALSE;
                            } else {
                                Boolean boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("com.amazon.privacypass"));
                                this.b = boolValueOf;
                                zBooleanValue = boolValueOf.booleanValue();
                            }
                        } catch (SecurityException e) {
                            com.iab.omid.library.appodeal.utils.d.a("Security exception when checking attestation capability", e);
                            this.b = Boolean.FALSE;
                            return false;
                        }
                    } catch (Exception e2) {
                        com.iab.omid.library.appodeal.utils.d.a("Unexpected error when checking attestation capability", e2);
                        this.b = Boolean.FALSE;
                        return false;
                    }
                } else {
                    this.b = Boolean.FALSE;
                }
                return false;
            }
            zBooleanValue = this.b.booleanValue();
            return zBooleanValue;
        }
    }

    public boolean c() {
        boolean zBooleanValue;
        int i;
        if (this.f5552a != null) {
            return this.f5552a.booleanValue();
        }
        synchronized (this) {
            if (this.f5552a != null) {
                zBooleanValue = this.f5552a.booleanValue();
            } else {
                Boolean boolValueOf = Boolean.valueOf(this.c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && (i = Build.VERSION.SDK_INT) >= 25 && i <= 30);
                this.f5552a = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            }
        }
        return zBooleanValue;
    }
}
