package io.bidmachine.rendering.internal.groups;

import io.bidmachine.rendering.internal.event.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f11058a;

    public c(b stateGroupController) {
        Intrinsics.checkNotNullParameter(stateGroupController, "stateGroupController");
        this.f11058a = stateGroupController;
    }

    @Override // io.bidmachine.rendering.internal.event.e
    public boolean a(List params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(params, 10));
        Iterator it = params.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return !this.f11058a.a(arrayList);
    }
}
