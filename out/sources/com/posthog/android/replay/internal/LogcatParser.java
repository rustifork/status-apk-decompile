package com.posthog.android.replay.internal;

import app.notifee.core.event.LogEvent;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
public class LogcatParser {
    public static final String DATE_TIME_MS_PATTERN = "(?:(\\d\\d\\d\\d)-)?(\\d\\d)-(\\d\\d)\\s+(\\d\\d):(\\d\\d):(\\d\\d)\\.(\\d\\d\\d)";
    private final Matcher mBufferBeginRe = BUFFER_BEGIN_RE.matcher("");
    private final Matcher mLogLineRe = LOG_LINE_RE.matcher("");
    public static final TimeZone UTC = TimeZone.getTimeZone("UTC");
    public static final Pattern BUFFER_BEGIN_RE = Pattern.compile("--------- beginning of (.*)");
    private static final Pattern LOG_LINE_RE = Pattern.compile("((?:(\\d\\d\\d\\d)-)?(\\d\\d)-(\\d\\d)\\s+(\\d\\d):(\\d\\d):(\\d\\d)\\.(\\d\\d\\d)\\s+(\\d+)\\s+(\\d+)\\s+(.)\\s+)(.*?):\\s(.*)");

    public LogLine parse(String str) {
        Matcher matcherMatch;
        try {
            if (match(this.mBufferBeginRe, str) == null && (matcherMatch = match(this.mLogLineRe, str)) != null) {
                LogLine logLine = new LogLine();
                logLine.time = parseCalendar(matcherMatch, 2, true);
                char cCharAt = matcherMatch.group(11).charAt(0);
                if (cCharAt == 'E' || cCharAt == 'F') {
                    logLine.level = "error";
                } else if (cCharAt == 'I') {
                    logLine.level = LogEvent.LEVEL_INFO;
                } else if (cCharAt == 'W') {
                    logLine.level = LogEvent.LEVEL_WARN;
                } else {
                    logLine.level = "debug";
                }
                logLine.tag = matcherMatch.group(12);
                logLine.text = matcherMatch.group(13);
                return logLine;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static Matcher match(Matcher matcher, String str) {
        matcher.reset(str);
        if (matcher.matches()) {
            return matcher;
        }
        return null;
    }

    private static GregorianCalendar parseCalendar(Matcher matcher, int i, boolean z) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (matcher.group(i) != null) {
            gregorianCalendar.set(1, Integer.parseInt(matcher.group(i)));
        }
        gregorianCalendar.set(2, Integer.parseInt(matcher.group(i + 1)) - 1);
        gregorianCalendar.set(5, Integer.parseInt(matcher.group(i + 2)));
        gregorianCalendar.set(11, Integer.parseInt(matcher.group(i + 3)));
        gregorianCalendar.set(12, Integer.parseInt(matcher.group(i + 4)));
        gregorianCalendar.set(13, Integer.parseInt(matcher.group(i + 5)));
        if (z) {
            gregorianCalendar.set(14, Integer.parseInt(matcher.group(i + 6)));
        }
        return gregorianCalendar;
    }
}
