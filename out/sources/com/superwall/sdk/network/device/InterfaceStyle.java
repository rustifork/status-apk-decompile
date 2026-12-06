package com.superwall.sdk.network.device;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DeviceHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/superwall/sdk/network/device/InterfaceStyle;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "LIGHT", "DARK", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InterfaceStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InterfaceStyle[] $VALUES;
    private final String rawValue;
    public static final InterfaceStyle LIGHT = new InterfaceStyle("LIGHT", 0, "Light");
    public static final InterfaceStyle DARK = new InterfaceStyle("DARK", 1, "Dark");

    private static final /* synthetic */ InterfaceStyle[] $values() {
        return new InterfaceStyle[]{LIGHT, DARK};
    }

    public static EnumEntries<InterfaceStyle> getEntries() {
        return $ENTRIES;
    }

    private InterfaceStyle(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        InterfaceStyle[] interfaceStyleArr$values = $values();
        $VALUES = interfaceStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(interfaceStyleArr$values);
    }

    public static InterfaceStyle valueOf(String str) {
        return (InterfaceStyle) Enum.valueOf(InterfaceStyle.class, str);
    }

    public static InterfaceStyle[] values() {
        return (InterfaceStyle[]) $VALUES.clone();
    }
}
