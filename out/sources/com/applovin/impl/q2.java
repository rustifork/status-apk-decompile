package com.applovin.impl;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes9.dex */
public class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.l f4960a;
    private final com.applovin.impl.sdk.p b;

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.p f4961a;
        private final u4 b;

        public a(com.applovin.impl.sdk.p pVar, u4 u4Var) {
            this.f4961a = pVar;
            this.b = u4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            try {
                com.applovin.impl.sdk.l.p().unbindService(this);
            } catch (Exception e) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.f4961a.d("LicenseVerificationManager", "Failed to unbind license service", e);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (com.applovin.impl.sdk.p.a()) {
                this.f4961a.a("LicenseVerificationManager", "License service connected: " + componentName);
            }
            int iNextInt = new SecureRandom().nextInt();
            b bVar = new b(this.f4961a, this.b, iNextInt, new Runnable() { // from class: com.applovin.impl.q2$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.android.vending.licensing.ILicensingService");
                parcelObtain.writeLong(iNextInt);
                parcelObtain.writeString(com.applovin.impl.sdk.l.p().getPackageName());
                parcelObtain.writeStrongBinder(bVar);
                if (iBinder.transact(1, parcelObtain, null, 1)) {
                } else {
                    throw new RemoteException("transact() returned false");
                }
            } catch (Exception e) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.f4961a.a("LicenseVerificationManager", "Failed to check license", e);
                }
                a();
                this.b.a((Object) e);
            } finally {
                parcelObtain.recycle();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            IllegalStateException illegalStateException = new IllegalStateException("License service disconnected");
            if (com.applovin.impl.sdk.p.a()) {
                this.f4961a.k("LicenseVerificationManager", illegalStateException.getMessage());
            }
            this.b.a((Object) illegalStateException);
        }
    }

    private static final class b extends Binder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.applovin.impl.sdk.p f4962a;
        private final u4 b;
        private final int c;
        private final Runnable d;

        public b(com.applovin.impl.sdk.p pVar, u4 u4Var, int i, Runnable runnable) {
            this.f4962a = pVar;
            this.b = u4Var;
            this.c = i;
            this.d = runnable;
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return "com.android.vending.licensing.ILicenseResultListener";
        }

        @Override // android.os.Binder
        protected boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            try {
                parcel.enforceInterface("com.android.vending.licensing.ILicenseResultListener");
                int i3 = parcel.readInt();
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (com.applovin.impl.sdk.p.a()) {
                    this.f4962a.a("LicenseVerificationManager", "Verified with code " + i3);
                }
                this.b.b(r2.a().b(string).a(string2).b(i3).a(this.c).a());
                if (parcel2 != null) {
                    parcel2.writeNoException();
                }
                return true;
            } catch (Throwable th) {
                try {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.f4962a.a("LicenseVerificationManager", "Exception handling verifyLicense callback", th);
                    }
                    this.b.a((Object) new Exception(th));
                    this.d.run();
                    return false;
                } finally {
                    this.d.run();
                }
            }
        }
    }

    public q2(com.applovin.impl.sdk.l lVar) {
        this.f4960a = lVar;
        this.b = lVar.Q();
    }

    public u4 a(long j) {
        u4 u4Var = new u4("verify_license");
        if (j > 0) {
            l6.a(j, u4Var, new Exception("License Verification Timed Out"), "verify_license_timeout", this.f4960a);
        }
        try {
            if (!com.applovin.impl.sdk.l.p().bindService(new Intent("com.android.vending.licensing.ILicensingService").setPackage("com.android.vending"), new a(this.b, u4Var), 1)) {
                Exception exc = new Exception("Failed to bind to license service");
                if (com.applovin.impl.sdk.p.a()) {
                    this.b.k("LicenseVerificationManager", exc.getMessage());
                }
                u4Var.a((Object) exc);
            }
            return u4Var;
        } catch (Exception e) {
            if (com.applovin.impl.sdk.p.a()) {
                this.b.a("LicenseVerificationManager", "Failed to verify license", e);
            }
            u4Var.a((Object) e);
            return u4Var;
        }
    }
}
