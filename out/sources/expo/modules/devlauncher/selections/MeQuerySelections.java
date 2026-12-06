package expo.modules.devlauncher.selections;

import com.apollographql.apollo.api.CompiledField;
import com.apollographql.apollo.api.CompiledGraphQL;
import com.apollographql.apollo.api.CompiledSelection;
import expo.modules.devlauncher.type.Account;
import expo.modules.devlauncher.type.GraphQLBoolean;
import expo.modules.devlauncher.type.GraphQLID;
import expo.modules.devlauncher.type.GraphQLInt;
import expo.modules.devlauncher.type.GraphQLString;
import expo.modules.devlauncher.type.UserActor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: MeQuerySelections.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lexpo/modules/devlauncher/selections/MeQuerySelections;", "", "<init>", "()V", "__ownerUserActor", "", "Lcom/apollographql/apollo/api/CompiledSelection;", "__accounts", "__meUserActor", "__root", "get__root", "()Ljava/util/List;", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MeQuerySelections {
    public static final int $stable;
    public static final MeQuerySelections INSTANCE = new MeQuerySelections();
    private static final List<CompiledSelection> __accounts;
    private static final List<CompiledSelection> __meUserActor;
    private static final List<CompiledSelection> __ownerUserActor;
    private static final List<CompiledSelection> __root;

    private MeQuerySelections() {
    }

    static {
        List<CompiledSelection> listListOf = CollectionsKt.listOf((Object[]) new CompiledField[]{new CompiledField.Builder("username", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("fullName", GraphQLString.INSTANCE.getType()).build(), new CompiledField.Builder("profilePhoto", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build()});
        __ownerUserActor = listListOf;
        List<CompiledSelection> listListOf2 = CollectionsKt.listOf((Object[]) new CompiledField[]{new CompiledField.Builder("id", CompiledGraphQL.m9277notNull(GraphQLID.INSTANCE.getType())).build(), new CompiledField.Builder("name", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("ownerUserActor", UserActor.INSTANCE.getType()).selections(listListOf).build()});
        __accounts = listListOf2;
        List<CompiledSelection> listListOf3 = CollectionsKt.listOf((Object[]) new CompiledField[]{new CompiledField.Builder("id", CompiledGraphQL.m9277notNull(GraphQLID.INSTANCE.getType())).build(), new CompiledField.Builder("appCount", CompiledGraphQL.m9277notNull(GraphQLInt.INSTANCE.getType())).build(), new CompiledField.Builder("profilePhoto", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("username", CompiledGraphQL.m9277notNull(GraphQLString.INSTANCE.getType())).build(), new CompiledField.Builder("isExpoAdmin", CompiledGraphQL.m9277notNull(GraphQLBoolean.INSTANCE.getType())).build(), new CompiledField.Builder("accounts", CompiledGraphQL.m9277notNull(CompiledGraphQL.m9276list(CompiledGraphQL.m9277notNull(Account.INSTANCE.getType())))).selections(listListOf2).build()});
        __meUserActor = listListOf3;
        __root = CollectionsKt.listOf(new CompiledField.Builder("meUserActor", UserActor.INSTANCE.getType()).selections(listListOf3).build());
        $stable = 8;
    }

    public final List<CompiledSelection> get__root() {
        return __root;
    }
}
