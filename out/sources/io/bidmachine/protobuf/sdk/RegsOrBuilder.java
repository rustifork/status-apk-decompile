package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.Regs;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface RegsOrBuilder extends MessageOrBuilder {
    Regs.CMP getCmp();

    Regs.CMPOrBuilder getCmpOrBuilder();

    MaskedSignals getMaskedSignals();

    MaskedSignalsOrBuilder getMaskedSignalsOrBuilder();

    RestrictionMode getPersistedMode();

    int getPersistedModeValue();

    Regs.Pub getPub();

    Regs.PubOrBuilder getPubOrBuilder();

    RestrictionKind getRestrictionKinds(int i);

    int getRestrictionKindsCount();

    List<RestrictionKind> getRestrictionKindsList();

    int getRestrictionKindsValue(int i);

    List<Integer> getRestrictionKindsValueList();

    boolean hasCmp();

    boolean hasMaskedSignals();

    boolean hasPub();
}
