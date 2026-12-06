package app.notifee.core.model;

import android.os.Bundle;
import androidx.compose.material3.internal.CalendarModelKt;
import java.util.concurrent.TimeUnit;
import n.o.t.i.f.e.e.p;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f4255a;
    public int b;
    public TimeUnit c;
    public Boolean d;
    public EnumC0151a e;
    public String f;
    public Long g;

    /* JADX INFO: renamed from: app.notifee.core.model.a$a, reason: collision with other inner class name */
    public enum EnumC0151a {
        SET,
        SET_AND_ALLOW_WHILE_IDLE,
        SET_EXACT,
        SET_EXACT_AND_ALLOW_WHILE_IDLE,
        SET_ALARM_CLOCK
    }

    public a(Bundle bundle) {
        this.b = -1;
        this.c = null;
        this.d = Boolean.FALSE;
        EnumC0151a enumC0151a = EnumC0151a.SET_EXACT;
        this.e = enumC0151a;
        this.f = null;
        this.g = null;
        this.f4255a = bundle;
        if (bundle.containsKey("repeatFrequency")) {
            int iA = p.a(this.f4255a.get("repeatFrequency"));
            this.g = Long.valueOf(p.b(this.f4255a.get("timestamp")));
            if (iA == 0) {
                this.b = 1;
                this.c = TimeUnit.HOURS;
                this.f = "HOURLY";
            } else if (iA == 1) {
                this.b = 1;
                this.c = TimeUnit.DAYS;
                this.f = "DAILY";
            } else if (iA == 2) {
                this.b = 7;
                this.c = TimeUnit.DAYS;
                this.f = "WEEKLY";
            }
        }
        if (!this.f4255a.containsKey("alarmManager")) {
            if (this.f4255a.containsKey("allowWhileIdle")) {
                this.d = Boolean.TRUE;
                this.e = EnumC0151a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
                return;
            }
            return;
        }
        this.d = Boolean.TRUE;
        Bundle bundle2 = this.f4255a.getBundle("alarmManager");
        Object obj = bundle2.get("type");
        int iA2 = obj != null ? p.a(obj) : 2;
        if (bundle2.containsKey("allowWhileIdle") && bundle2.getBoolean("allowWhileIdle")) {
            iA2 = 3;
        }
        if (iA2 == 0) {
            this.e = EnumC0151a.SET;
            return;
        }
        if (iA2 == 1) {
            this.e = EnumC0151a.SET_AND_ALLOW_WHILE_IDLE;
            return;
        }
        if (iA2 == 3) {
            this.e = EnumC0151a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
        } else if (iA2 != 4) {
            this.e = enumC0151a;
        } else {
            this.e = EnumC0151a.SET_ALARM_CLOCK;
        }
    }

    public void a() {
        long j;
        if (this.f == null) {
            return;
        }
        long jLongValue = this.g.longValue();
        String str = this.f;
        str.getClass();
        str.hashCode();
        switch (str) {
            case "WEEKLY":
                j = 604800000;
                break;
            case "DAILY":
                j = CalendarModelKt.MillisecondsIn24Hours;
                break;
            case "HOURLY":
                j = 3600000;
                break;
            default:
                j = 0;
                break;
        }
        while (jLongValue < System.currentTimeMillis()) {
            jLongValue += j;
        }
        this.g = Long.valueOf(jLongValue);
    }
}
