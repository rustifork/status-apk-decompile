package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RRMouseInteraction.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/posthog/internal/replay/RRMouseInteraction;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MouseUp", "MouseDown", "Click", "ContextMenu", "DblClick", "Focus", "Blur", "TouchStart", "TouchMoveDeparted", "TouchEnd", "TouchCancel", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRMouseInteraction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RRMouseInteraction[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final RRMouseInteraction MouseUp = new RRMouseInteraction("MouseUp", 0, 0);
    public static final RRMouseInteraction MouseDown = new RRMouseInteraction("MouseDown", 1, 1);
    public static final RRMouseInteraction Click = new RRMouseInteraction("Click", 2, 2);
    public static final RRMouseInteraction ContextMenu = new RRMouseInteraction("ContextMenu", 3, 3);
    public static final RRMouseInteraction DblClick = new RRMouseInteraction("DblClick", 4, 4);
    public static final RRMouseInteraction Focus = new RRMouseInteraction("Focus", 5, 5);
    public static final RRMouseInteraction Blur = new RRMouseInteraction("Blur", 6, 6);
    public static final RRMouseInteraction TouchStart = new RRMouseInteraction("TouchStart", 7, 7);
    public static final RRMouseInteraction TouchMoveDeparted = new RRMouseInteraction("TouchMoveDeparted", 8, 8);
    public static final RRMouseInteraction TouchEnd = new RRMouseInteraction("TouchEnd", 9, 9);
    public static final RRMouseInteraction TouchCancel = new RRMouseInteraction("TouchCancel", 10, 10);

    private static final /* synthetic */ RRMouseInteraction[] $values() {
        return new RRMouseInteraction[]{MouseUp, MouseDown, Click, ContextMenu, DblClick, Focus, Blur, TouchStart, TouchMoveDeparted, TouchEnd, TouchCancel};
    }

    public static EnumEntries<RRMouseInteraction> getEntries() {
        return $ENTRIES;
    }

    private RRMouseInteraction(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        RRMouseInteraction[] rRMouseInteractionArr$values = $values();
        $VALUES = rRMouseInteractionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rRMouseInteractionArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: RRMouseInteraction.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/internal/replay/RRMouseInteraction$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/internal/replay/RRMouseInteraction;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RRMouseInteraction fromValue(int value) {
            switch (value) {
                case 0:
                    return RRMouseInteraction.MouseUp;
                case 1:
                    return RRMouseInteraction.MouseDown;
                case 2:
                    return RRMouseInteraction.Click;
                case 3:
                    return RRMouseInteraction.ContextMenu;
                case 4:
                    return RRMouseInteraction.DblClick;
                case 5:
                    return RRMouseInteraction.Focus;
                case 6:
                    return RRMouseInteraction.Blur;
                case 7:
                    return RRMouseInteraction.TouchStart;
                case 8:
                    return RRMouseInteraction.TouchMoveDeparted;
                case 9:
                    return RRMouseInteraction.TouchEnd;
                case 10:
                    return RRMouseInteraction.TouchCancel;
                default:
                    return null;
            }
        }
    }

    public static RRMouseInteraction valueOf(String str) {
        return (RRMouseInteraction) Enum.valueOf(RRMouseInteraction.class, str);
    }

    public static RRMouseInteraction[] values() {
        return (RRMouseInteraction[]) $VALUES.clone();
    }
}
