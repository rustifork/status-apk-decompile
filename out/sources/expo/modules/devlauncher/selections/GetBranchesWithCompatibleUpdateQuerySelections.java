package expo.modules.devlauncher.selections;

import com.apollographql.apollo.api.CompiledArgument;
import com.apollographql.apollo.api.CompiledField;
import com.apollographql.apollo.api.CompiledGraphQL;
import com.apollographql.apollo.api.CompiledSelection;
import com.apollographql.apollo.api.CompiledVariable;
import com.mbridge.msdk.MBridgeConstans;
import expo.modules.devlauncher.type.App;
import expo.modules.devlauncher.type.AppQuery;
import expo.modules.devlauncher.type.DateTime;
import expo.modules.devlauncher.type.GraphQLID;
import expo.modules.devlauncher.type.GraphQLString;
import expo.modules.devlauncher.type.Update;
import expo.modules.devlauncher.type.UpdateBranch;
import expo.modules.updates.UpdatesConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: GetBranchesWithCompatibleUpdateQuerySelections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lexpo/modules/devlauncher/selections/GetBranchesWithCompatibleUpdateQuerySelections;", "", "<init>", "()V", "__updates", "", "Lcom/apollographql/apollo/api/CompiledSelection;", "__updateBranches", "__byId", "__app", "__root", "get__root", "()Ljava/util/List;", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetBranchesWithCompatibleUpdateQuerySelections {
    public static final int $stable;
    public static final GetBranchesWithCompatibleUpdateQuerySelections INSTANCE = new GetBranchesWithCompatibleUpdateQuerySelections();
    private static final List<CompiledSelection> __app;
    private static final List<CompiledSelection> __byId;
    private static final List<CompiledSelection> __root;
    private static final List<CompiledSelection> __updateBranches;
    private static final List<CompiledSelection> __updates;

    private GetBranchesWithCompatibleUpdateQuerySelections() {
    }

    static {
        List<CompiledSelection> listListOf = CollectionsKt.listOf((Object[]) new CompiledField[]{new CompiledField.Builder("id", CompiledGraphQL.m9277notNull(GraphQLID.INSTANCE.getType())).build(), new CompiledField.Builder("message", GraphQLString.INSTANCE.getType()).build(), new CompiledField.Builder(UpdatesConfiguration.UPDATES_CONFIGURATION_RUNTIME_VERSION_KEY, CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("createdAt", CompiledGraphQL.m9277notNull(DateTime.INSTANCE.getType())).build(), new CompiledField.Builder("manifestPermalink", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build()});
        __updates = listListOf;
        List<CompiledSelection> listListOf2 = CollectionsKt.listOf((Object[]) new CompiledField[]{new CompiledField.Builder("id", CompiledGraphQL.m9277notNull(GraphQLID.INSTANCE.getType())).build(), new CompiledField.Builder("name", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("updates", CompiledGraphQL.m9277notNull(CompiledGraphQL.m9276list(CompiledGraphQL.m9277notNull(Update.INSTANCE.getType())))).alias("compatibleUpdates").arguments(CollectionsKt.listOf((Object[]) new CompiledArgument[]{new CompiledArgument.Builder(UpdateBranch.INSTANCE.get__updates_filter()).value(MapsKt.mapOf(TuplesKt.to("platform", new CompiledVariable("platform")), TuplesKt.to("runtimeVersions", CollectionsKt.listOf(new CompiledVariable(UpdatesConfiguration.UPDATES_CONFIGURATION_RUNTIME_VERSION_KEY))))).build(), new CompiledArgument.Builder(UpdateBranch.INSTANCE.get__updates_limit()).value(1).build(), new CompiledArgument.Builder(UpdateBranch.INSTANCE.get__updates_offset()).value(0).build()})).selections(listListOf).build()});
        __updateBranches = listListOf2;
        List<CompiledSelection> listListOf3 = CollectionsKt.listOf(new CompiledField.Builder("updateBranches", CompiledGraphQL.m9277notNull(CompiledGraphQL.m9276list(CompiledGraphQL.m9277notNull(UpdateBranch.INSTANCE.getType())))).arguments(CollectionsKt.listOf((Object[]) new CompiledArgument[]{new CompiledArgument.Builder(App.INSTANCE.get__updateBranches_limit()).value(new CompiledVariable("limit")).build(), new CompiledArgument.Builder(App.INSTANCE.get__updateBranches_offset()).value(new CompiledVariable("offset")).build()})).selections(listListOf2).build());
        __byId = listListOf3;
        List<CompiledSelection> listListOf4 = CollectionsKt.listOf(new CompiledField.Builder("byId", CompiledGraphQL.m9277notNull(App.INSTANCE.getType())).arguments(CollectionsKt.listOf(new CompiledArgument.Builder(AppQuery.INSTANCE.get__byId_appId()).value(new CompiledVariable("appId")).build())).selections(listListOf3).build());
        __app = listListOf4;
        __root = CollectionsKt.listOf(new CompiledField.Builder(MBridgeConstans.DYNAMIC_VIEW_WX_APP, CompiledGraphQL.m9277notNull(AppQuery.INSTANCE.getType())).selections(listListOf4).build());
        $stable = 8;
    }

    public final List<CompiledSelection> get__root() {
        return __root;
    }
}
