package com.superwall.sdk.logger;

import app.notifee.core.event.LogEvent;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import com.revenuecat.purchases.strings.Emojis;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LogLevel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/superwall/sdk/logger/LogLevel;", "", "level", "", "<init>", "(Ljava/lang/String;II)V", "getLevel", "()I", "debug", LogEvent.LEVEL_INFO, LogEvent.LEVEL_WARN, "error", "none", InAppPurchaseConstants.METHOD_TO_STRING, "", "getDescriptionEmoji", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogLevel[] $VALUES;
    private final int level;
    public static final LogLevel debug = new LogLevel("debug", 0, 10);
    public static final LogLevel info = new LogLevel(LogEvent.LEVEL_INFO, 1, 20);
    public static final LogLevel warn = new LogLevel(LogEvent.LEVEL_WARN, 2, 30);
    public static final LogLevel error = new LogLevel("error", 3, 40);
    public static final LogLevel none = new LogLevel("none", 4, 99);

    /* JADX INFO: compiled from: LogLevel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.debug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.info.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.warn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.error.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.none.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{debug, info, warn, error, none};
    }

    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    private LogLevel(String str, int i, int i2) {
        this.level = i2;
    }

    public final int getLevel() {
        return this.level;
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr$values);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "DEBUG";
        }
        if (i == 2) {
            return "INFO";
        }
        if (i == 3) {
            return "WARN";
        }
        if (i == 4) {
            return HybridPurchaseLogicBridge.RESULT_ERROR;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "NONE";
    }

    public final String getDescriptionEmoji() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "💬";
        }
        if (i == 2) {
            return Emojis.INFO;
        }
        if (i == 3) {
            return Emojis.WARNING;
        }
        if (i == 4) {
            return Emojis.DOUBLE_EXCLAMATION;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "";
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }
}
