package io.bidmachine.rendering.internal.groups;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11057a;
    private final HashSet b;

    public a(List initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.f11057a = initial;
        this.b = new HashSet(initial);
    }

    private final void b(String str) {
        if (this.b.contains(str)) {
            return;
        }
        this.b.add(str);
    }

    private final void c(String str) {
        if (StringsKt.startsWith$default(str, "&", false, 2, (Object) null)) {
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            b(strSubstring);
        } else if (StringsKt.startsWith$default(str, "!", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            e(strSubstring2);
        }
    }

    private final void e(String str) {
        if (Intrinsics.areEqual(str, "default")) {
            return;
        }
        this.b.remove(str);
    }

    @Override // io.bidmachine.rendering.internal.groups.b
    public boolean a(List stateGroups) {
        boolean z;
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        synchronized (this.b) {
            if (stateGroups.isEmpty()) {
                z = true;
                break;
            }
            if (!stateGroups.isEmpty()) {
                Iterator it = stateGroups.iterator();
                while (it.hasNext()) {
                    if (d((String) it.next())) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(String stateGroup) {
        boolean z;
        Intrinsics.checkNotNullParameter(stateGroup, "stateGroup");
        synchronized (this.b) {
            if (!Intrinsics.areEqual(stateGroup, "default")) {
                z = this.b.contains(stateGroup);
            }
        }
        return z;
    }

    @Override // io.bidmachine.rendering.internal.groups.b
    public void a(String stateGroups) {
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        synchronized (this.b) {
            List listSplit$default = StringsKt.split$default((CharSequence) stateGroups, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                c((String) it2.next());
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
