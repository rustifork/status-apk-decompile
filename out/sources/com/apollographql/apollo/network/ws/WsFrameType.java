package com.apollographql.apollo.network.ws;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WsProtocol.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apollographql/apollo/network/ws/WsFrameType;", "", "<init>", "(Ljava/lang/String;I)V", "Text", "Binary", "apollo-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WsFrameType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WsFrameType[] $VALUES;
    public static final WsFrameType Text = new WsFrameType("Text", 0);
    public static final WsFrameType Binary = new WsFrameType("Binary", 1);

    private static final /* synthetic */ WsFrameType[] $values() {
        return new WsFrameType[]{Text, Binary};
    }

    public static EnumEntries<WsFrameType> getEntries() {
        return $ENTRIES;
    }

    private WsFrameType(String str, int i) {
    }

    static {
        WsFrameType[] wsFrameTypeArr$values = $values();
        $VALUES = wsFrameTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(wsFrameTypeArr$values);
    }

    public static WsFrameType valueOf(String str) {
        return (WsFrameType) Enum.valueOf(WsFrameType.class, str);
    }

    public static WsFrameType[] values() {
        return (WsFrameType[]) $VALUES.clone();
    }
}
