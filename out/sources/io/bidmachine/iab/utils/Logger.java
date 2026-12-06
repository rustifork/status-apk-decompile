package io.bidmachine.iab.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated(since = "3.6.0")
public class Logger {
    private static LogLevel c = LogLevel.error;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10682a;
    private final List b = new CopyOnWriteArrayList();

    @Deprecated(since = "3.6.0")
    public enum LogLevel {
        debug(1),
        info(2),
        warning(3),
        error(4),
        none(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10683a;

        LogLevel(int value) {
            this.f10683a = value;
        }

        public static LogLevel fromLogLevel(int logLevel) {
            return logLevel != 3 ? logLevel != 4 ? logLevel != 5 ? logLevel != 6 ? none : error : warning : info : debug;
        }

        public static int toLogLevel(LogLevel logLevel) {
            int i = a.f10684a[logLevel.ordinal()];
            if (i == 1) {
                return 3;
            }
            if (i == 2) {
                return 6;
            }
            if (i != 3) {
                return i != 4 ? Integer.MAX_VALUE : 4;
            }
            return 5;
        }

        public int getValue() {
            return this.f10683a;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10684a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            f10684a = iArr;
            try {
                iArr[LogLevel.debug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10684a[LogLevel.error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10684a[LogLevel.warning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10684a[LogLevel.info.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Logger(String tag) {
        this.f10682a = tag;
    }

    private void a(LogLevel logLevel, String str) {
        int i = a.f10684a[logLevel.ordinal()];
        if (i == 1) {
            Log.d(this.f10682a, str);
        } else if (i == 2) {
            Log.e(this.f10682a, str);
        } else {
            if (i != 3) {
                return;
            }
            Log.w(this.f10682a, str);
        }
    }

    private void b(LogLevel logLevel, String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((LogListener) it.next()).onLog(logLevel, this.f10682a, str);
        }
    }

    public void addLogListener(LogListener logListener) {
        if (logListener != null) {
            this.b.add(logListener);
        }
    }

    public boolean canSendDLog() {
        return a(LogLevel.debug);
    }

    public boolean canSendELog() {
        return a(LogLevel.error);
    }

    public boolean canSendWLog() {
        return a(LogLevel.warning);
    }

    public void d(String subTag, String message, Object... args) {
        a(LogLevel.debug, subTag, message, args);
    }

    public void e(String subTag, String message, Object... args) {
        a(LogLevel.error, subTag, message, args);
    }

    public LogLevel getLoggingLevel() {
        return c;
    }

    public boolean removeLogListener(LogListener logListener) {
        return logListener != null && this.b.remove(logListener);
    }

    public void setLoggingLevel(LogLevel logLevel) {
        Log.d(this.f10682a, String.format("Changing logging level. From: %s, To: %s", c, logLevel));
        c = logLevel;
    }

    public void w(String subTag, String message, Object... args) {
        a(LogLevel.warning, subTag, message, args);
    }

    public void e(String subTag, Throwable throwable) {
        a(LogLevel.error, subTag, throwable.toString(), new Object[0]);
    }

    private boolean b(LogLevel logLevel) {
        LogLevel logLevel2 = c;
        return logLevel2 != null && logLevel2.getValue() <= logLevel.getValue();
    }

    private void a(LogLevel logLevel, String str, String str2, Object... objArr) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        boolean zB = b(logLevel);
        boolean zA = a();
        if (zB || zA) {
            String strA = a(str, str2, objArr);
            if (zB) {
                a(logLevel, strA);
            }
            if (zA) {
                b(logLevel, strA);
            }
        }
    }

    private boolean a(LogLevel logLevel) {
        return b(logLevel) || a();
    }

    private boolean a() {
        return !this.b.isEmpty();
    }

    private static String a(String str, String str2, Object... objArr) {
        String strA = a(str, str2);
        if (objArr == null || objArr.length == 0) {
            return strA;
        }
        try {
            return String.format(strA, objArr);
        } catch (Throwable unused) {
            return strA;
        }
    }

    private static String a(String str, String str2) {
        return String.format("[%s] %s", str, str2);
    }
}
