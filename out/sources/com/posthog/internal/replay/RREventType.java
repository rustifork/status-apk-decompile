package com.posthog.internal.replay;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RREventType.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/posthog/internal/replay/RREventType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "DomContentLoaded", "Load", "FullSnapshot", "IncrementalSnapshot", "Meta", TypedValues.Custom.NAME, "Plugin", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RREventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RREventType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final RREventType DomContentLoaded = new RREventType("DomContentLoaded", 0, 0);
    public static final RREventType Load = new RREventType("Load", 1, 1);
    public static final RREventType FullSnapshot = new RREventType("FullSnapshot", 2, 2);
    public static final RREventType IncrementalSnapshot = new RREventType("IncrementalSnapshot", 3, 3);
    public static final RREventType Meta = new RREventType("Meta", 4, 4);
    public static final RREventType Custom = new RREventType(TypedValues.Custom.NAME, 5, 5);
    public static final RREventType Plugin = new RREventType("Plugin", 6, 6);

    private static final /* synthetic */ RREventType[] $values() {
        return new RREventType[]{DomContentLoaded, Load, FullSnapshot, IncrementalSnapshot, Meta, Custom, Plugin};
    }

    public static EnumEntries<RREventType> getEntries() {
        return $ENTRIES;
    }

    private RREventType(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        RREventType[] rREventTypeArr$values = $values();
        $VALUES = rREventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rREventTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: RREventType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/internal/replay/RREventType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/internal/replay/RREventType;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RREventType fromValue(int value) {
            switch (value) {
                case 0:
                    return RREventType.DomContentLoaded;
                case 1:
                    return RREventType.Load;
                case 2:
                    return RREventType.FullSnapshot;
                case 3:
                    return RREventType.IncrementalSnapshot;
                case 4:
                    return RREventType.Meta;
                case 5:
                    return RREventType.Custom;
                case 6:
                    return RREventType.Plugin;
                default:
                    return null;
            }
        }
    }

    public static RREventType valueOf(String str) {
        return (RREventType) Enum.valueOf(RREventType.class, str);
    }

    public static RREventType[] values() {
        return (RREventType[]) $VALUES.clone();
    }
}
