package com.apm.insight.runtime;

import android.text.TextUtils;
import androidx.compose.material3.internal.CalendarModelKt;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: ProcessTrack.java */
/* JADX INFO: loaded from: classes9.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static File f4622a;

    public static File a(long j) {
        return new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/ProcessTrack/" + ((j - (j % CalendarModelKt.MillisecondsIn24Hours)) / CalendarModelKt.MillisecondsIn24Hours));
    }

    public static HashMap<String, a> a(long j, String str) throws Throwable {
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/ProcessTrack/" + ((j - (j % CalendarModelKt.MillisecondsIn24Hours)) / CalendarModelKt.MillisecondsIn24Hours));
        String[] list = file.list();
        HashMap<String, a> map = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file2, length > 1048576 ? length - 524288 : 0L);
                    int length2 = jSONArrayA.length() - 1;
                    while (true) {
                        if (length2 >= 0) {
                            String strOptString = jSONArrayA.optString(length2);
                            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith(str)) {
                                map.put(str2.replace('_', AbstractJsonLexerKt.COLON).replace(".txt", ""), new a(strOptString));
                                break;
                            }
                            length2--;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
        return map;
    }

    /* JADX INFO: compiled from: ProcessTrack.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4623a;
        private String b;
        private long c;

        a(String str) {
            String[] strArrSplit = str.split("\\s+");
            if (strArrSplit.length == 3) {
                this.b = strArrSplit[0];
                this.f4623a = strArrSplit[1];
                try {
                    this.c = Long.parseLong(strArrSplit[2]);
                    return;
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    j.a(new RuntimeException("err ProcessTrack line:".concat(String.valueOf(str)), th), "NPTH_CATCH");
                    return;
                }
            }
            com.apm.insight.c.a();
            j.a(new RuntimeException("err ProcessTrack line:".concat(String.valueOf(str))), "NPTH_CATCH");
        }
    }

    public static void a(String str, String str2) {
        File file;
        try {
            if (f4622a == null) {
                String strC = com.apm.insight.l.a.c(com.apm.insight.e.g());
                if (strC == null) {
                    file = null;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    f4622a = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/ProcessTrack/" + ((jCurrentTimeMillis - (jCurrentTimeMillis % CalendarModelKt.MillisecondsIn24Hours)) / CalendarModelKt.MillisecondsIn24Hours) + '/' + strC.replace(AbstractJsonLexerKt.COLON, '_') + ".txt");
                    file = f4622a;
                }
            } else {
                file = f4622a;
            }
            if (file != null) {
                com.apm.insight.l.f.a(file, str + ' ' + str2 + ' ' + System.currentTimeMillis() + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }
}
