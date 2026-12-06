package com.apm.insight.i;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.apm.insight.runtime.o;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceUuidFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UUID f4540a = null;
    private static String b = "";

    public static synchronized String a(Context context) {
        if (TextUtils.isEmpty(b)) {
            new a(context);
            UUID uuid = f4540a;
            if (uuid != null) {
                b = uuid.toString();
            }
        }
        return b;
    }

    private a(Context context) {
        String string;
        if (f4540a == null) {
            synchronized (a.class) {
                if (f4540a == null) {
                    String strC = o.a().c();
                    if (strC != null) {
                        f4540a = UUID.fromString(strC);
                    } else {
                        try {
                            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused) {
                            string = null;
                        }
                        try {
                            if (string != null) {
                                f4540a = UUID.nameUUIDFromBytes(string.getBytes("utf8"));
                            } else {
                                f4540a = UUID.randomUUID();
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            o.a().b(f4540a.toString());
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
    }
}
