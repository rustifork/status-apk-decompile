package com.posthog.internal.replay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RRIncrementalSource.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/posthog/internal/replay/RRIncrementalSource;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Mutation", "MouseMove", "MouseInteraction", "Scroll", "ViewportResize", "Input", "TouchMove", "MediaInteraction", "StyleSheetRule", "CanvasMutation", "Font", "Log", "Drag", "StyleDeclaration", "Selection", "AdoptedStyleSheet", "CustomElement", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RRIncrementalSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RRIncrementalSource[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final RRIncrementalSource Mutation = new RRIncrementalSource("Mutation", 0, 0);
    public static final RRIncrementalSource MouseMove = new RRIncrementalSource("MouseMove", 1, 1);
    public static final RRIncrementalSource MouseInteraction = new RRIncrementalSource("MouseInteraction", 2, 2);
    public static final RRIncrementalSource Scroll = new RRIncrementalSource("Scroll", 3, 3);
    public static final RRIncrementalSource ViewportResize = new RRIncrementalSource("ViewportResize", 4, 4);
    public static final RRIncrementalSource Input = new RRIncrementalSource("Input", 5, 5);
    public static final RRIncrementalSource TouchMove = new RRIncrementalSource("TouchMove", 6, 6);
    public static final RRIncrementalSource MediaInteraction = new RRIncrementalSource("MediaInteraction", 7, 7);
    public static final RRIncrementalSource StyleSheetRule = new RRIncrementalSource("StyleSheetRule", 8, 8);
    public static final RRIncrementalSource CanvasMutation = new RRIncrementalSource("CanvasMutation", 9, 9);
    public static final RRIncrementalSource Font = new RRIncrementalSource("Font", 10, 10);
    public static final RRIncrementalSource Log = new RRIncrementalSource("Log", 11, 11);
    public static final RRIncrementalSource Drag = new RRIncrementalSource("Drag", 12, 12);
    public static final RRIncrementalSource StyleDeclaration = new RRIncrementalSource("StyleDeclaration", 13, 13);
    public static final RRIncrementalSource Selection = new RRIncrementalSource("Selection", 14, 14);
    public static final RRIncrementalSource AdoptedStyleSheet = new RRIncrementalSource("AdoptedStyleSheet", 15, 15);
    public static final RRIncrementalSource CustomElement = new RRIncrementalSource("CustomElement", 16, 16);

    private static final /* synthetic */ RRIncrementalSource[] $values() {
        return new RRIncrementalSource[]{Mutation, MouseMove, MouseInteraction, Scroll, ViewportResize, Input, TouchMove, MediaInteraction, StyleSheetRule, CanvasMutation, Font, Log, Drag, StyleDeclaration, Selection, AdoptedStyleSheet, CustomElement};
    }

    public static EnumEntries<RRIncrementalSource> getEntries() {
        return $ENTRIES;
    }

    private RRIncrementalSource(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        RRIncrementalSource[] rRIncrementalSourceArr$values = $values();
        $VALUES = rRIncrementalSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rRIncrementalSourceArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: RRIncrementalSource.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/internal/replay/RRIncrementalSource$Companion;", "", "<init>", "()V", "fromValue", "Lcom/posthog/internal/replay/RRIncrementalSource;", "value", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RRIncrementalSource fromValue(int value) {
            switch (value) {
                case 0:
                    return RRIncrementalSource.Mutation;
                case 1:
                    return RRIncrementalSource.MouseMove;
                case 2:
                    return RRIncrementalSource.MouseInteraction;
                case 3:
                    return RRIncrementalSource.Scroll;
                case 4:
                    return RRIncrementalSource.ViewportResize;
                case 5:
                    return RRIncrementalSource.Input;
                case 6:
                    return RRIncrementalSource.TouchMove;
                case 7:
                    return RRIncrementalSource.MediaInteraction;
                case 8:
                    return RRIncrementalSource.StyleSheetRule;
                case 9:
                    return RRIncrementalSource.CanvasMutation;
                case 10:
                    return RRIncrementalSource.Font;
                case 11:
                    return RRIncrementalSource.Log;
                case 12:
                    return RRIncrementalSource.Drag;
                case 13:
                    return RRIncrementalSource.StyleDeclaration;
                case 14:
                    return RRIncrementalSource.Selection;
                case 15:
                    return RRIncrementalSource.AdoptedStyleSheet;
                case 16:
                    return RRIncrementalSource.CustomElement;
                default:
                    return null;
            }
        }
    }

    public static RRIncrementalSource valueOf(String str) {
        return (RRIncrementalSource) Enum.valueOf(RRIncrementalSource.class, str);
    }

    public static RRIncrementalSource[] values() {
        return (RRIncrementalSource[]) $VALUES.clone();
    }
}
