package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ViewabilityConfigurationOrBuilder extends MessageOrBuilder {
    ViewabilityRule getRules(int i);

    int getRulesCount();

    List<ViewabilityRule> getRulesList();

    ViewabilityRuleOrBuilder getRulesOrBuilder(int i);

    List<? extends ViewabilityRuleOrBuilder> getRulesOrBuilderList();
}
