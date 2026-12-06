package app.notifee.core;

import android.util.Log;
import app.notifee.core.event.LogEvent;
import n.o.t.i.f.e.e.g;

/* JADX INFO: loaded from: classes8.dex */
public class Logger {
    public static String a(String str, String str2) {
        return "(" + str + "): " + str2;
    }

    public static void d(String str, String str2) {
        Log.d("NOTIFEE", a(str, str2));
    }

    public static void e(String str, String str2, Exception exc) {
        Log.e("NOTIFEE", a(str, str2), exc);
        g.a(new LogEvent("error", str, str2, exc));
    }

    public static void i(String str, String str2) {
        Log.i("NOTIFEE", a(str, str2));
    }

    public static void v(String str, String str2) {
        Log.v("NOTIFEE", a(str, str2));
    }

    public static void w(String str, String str2) {
        Log.w("NOTIFEE", a(str, str2));
    }

    public static void e(String str, String str2) {
        Log.e("NOTIFEE", a(str, str2));
        g.a(new LogEvent("error", str, str2));
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e("NOTIFEE", a(str, str2), th);
        g.a(new LogEvent("error", str, str2, th));
    }
}
