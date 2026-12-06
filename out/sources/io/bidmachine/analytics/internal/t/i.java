package io.bidmachine.analytics.internal.t;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f10482a = new SimpleDateFormat("yyyy-dd-MM HH:mm:ss.SSS", Locale.getDefault());

    public final Long a(String str) throws ParseException {
        Date date = this.f10482a.parse(Calendar.getInstance().get(1) + Soundex.SILENT_MARKER + str);
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }
}
