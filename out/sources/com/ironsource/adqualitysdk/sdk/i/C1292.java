package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1292 extends AbstractC1240 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public WeakReference f3924;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public WeakReference f3925;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final WeakHashMap f3926 = new WeakHashMap();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            synchronized (AbstractC1240.class) {
                if (this.f3925 == null) {
                    this.f3925 = new WeakReference(activity);
                    AbstractC5073n.m10819(new C1308(activity));
                    AbstractC1240.class.notifyAll();
                }
            }
            Iterator it = m11300().iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityCreated(activity, bundle);
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("UyxWkvCSUhlyJVqJ8pJ7PH0zTZX/m2wjcTJPmfKb\n", "FEA58JH+HnA=\n"), StringFog.decrypt("dRUvpRUedHAQCDOLBEp0aFkTJIkVW3xqVQM=\n", "MGddymc+HR4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f3821);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityDestroyed(activity);
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("mtLelZPr3i2729KOkev3CLTNxZKc4uAXuMzHnpHi\n", "3b6x9/KHkkQ=\n"), StringFog.decrypt("4Fiu1EwXqHOFRbL6XUOoa8xepf9bRLVvylO53w==\n", "pSrcuz43wR0=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f3821);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityPaused(activity);
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("BvZ7Q/3qaQ0n/3dY/+pAKCjpYETy41c3JOhiSP/j\n", "QZoUIZyGJWQ=\n"), StringFog.decrypt("zz3vgZsM/FCqIPOvilj8SOM75L6IWeZb7g==\n", "ik+d7ukslT4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ArrayList arrayList;
        try {
            this.f3925 = new WeakReference(activity);
            AbstractC5073n.m10819(new C1308(activity));
            synchronized (this) {
                arrayList = new ArrayList(this.f3821);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityResumed(activity);
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("AuHXm5TDfD4j6NuAlsNVGyz+zJybykIEIP/OkJbK\n", "RY24+fWvMFc=\n"), StringFog.decrypt("DcWnchiFS+Bo2LtcCdFL+CHDrE8P1lfjLdM=\n", "SLfVHWqlIo4=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ArrayList arrayList;
        try {
            synchronized (this) {
                arrayList = new ArrayList(this.f3821);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivitySaveInstanceState(activity, bundle);
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("nkXGCxZHB6+/TMoQFEcuirBa3QwZTjmVvFvfABRO\n", "2SmpaXcrS8Y=\n"), StringFog.decrypt("HS29nlwYx1d4MKGwTUzHTzErtqJPTstwNiy7kEBby2osPruU\n", "WF/P8S44rjk=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            if (this.f3925 == null) {
                this.f3925 = new WeakReference(activity);
                AbstractC5073n.m10819(new C1308(activity));
            }
            synchronized (this) {
                this.f3926.put(activity, Boolean.TRUE);
            }
            Iterator it = m11300().iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityStarted(activity);
            }
            if (activity.getLocalClassName().equals(StringFog.decrypt("ASPJsd71Vksbf8Cx2/deRgc+isrF8ktGMiDF5s7pb00NNN3eyO9WSQs43Q==\n", "Ykykn6ubPz8=\n"))) {
                return;
            }
            synchronized (this) {
                if (this.f3926.size() == 1 && !this.f3822) {
                    m11314(activity);
                }
            }
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("nwhg89U4eQu+AWzo1zhQLrEXe/TaMUcxvRZ5+Ncx\n", "2GQPkbRUNWI=\n"), StringFog.decrypt("XKzID3M9lfg5sdQhYmmV4HCqwzN1fI7ifLo=\n", "Gd66YAEd/JY=\n"), (Throwable) e, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int size;
        try {
            Iterator it = m11300().iterator();
            while (it.hasNext()) {
                ((InterfaceC0662) it.next()).onActivityStopped(activity);
            }
            this.f3822 = activity.isChangingConfigurations();
            synchronized (this) {
                if (!this.f3926.containsKey(activity) || activity.getLocalClassName().equals(StringFog.decrypt("arE/QRGM11tw7TZBFI7fVmysfDoKi8pWWbIzFgGQ7l1mpisuB5bXWWCqKw==\n", "Cd5Sb2Tivi8=\n"))) {
                    size = -1;
                } else {
                    this.f3926.remove(activity);
                    size = this.f3926.size();
                }
            }
            if (size <= -1 || size != 0 || this.f3822) {
                return;
            }
            m11315(activity);
        } catch (Exception e) {
            AbstractC1303.m11318(StringFog.decrypt("0RfzhJmlCJHwHv+fm6UhtP8I6IOWrDar8wnqj5us\n", "lnuc5vjJRPg=\n"), StringFog.decrypt("xUAnjWVZzVSgXTujdA3NTOlGLLFjFtRK5VY=\n", "gDJV4hd5pDo=\n"), (Throwable) e, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﻛ */
    public final synchronized boolean mo11299() {
        return this.f3926.size() > 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11314(Activity activity) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3821);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0662) it.next()).mo10884(activity);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void mo11302(Application application, Activity activity) {
        if (this.f3924 == null) {
            this.f3924 = new WeakReference(application);
            if (activity != null) {
                this.f3925 = new WeakReference(activity);
                AbstractC5073n.m10819(new C1308(activity));
                synchronized (this) {
                    this.f3926.put(activity, Boolean.TRUE);
                }
            }
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﾒ */
    public final Activity mo11301() {
        WeakReference weakReference = this.f3925;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11315(Activity activity) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3821);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0662) it.next()).mo10885(activity);
        }
    }
}
