package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.model.EventType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements io.bidmachine.rendering.internal.event.e {
    private static final a c = new a(null);
    private static final List d = CollectionsKt.listOf(EventType.OnClick);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10938a;
    private final Function0 b;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(b animationController, Function0 function0) {
        Intrinsics.checkNotNullParameter(animationController, "animationController");
        this.f10938a = animationController;
        this.b = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // io.bidmachine.rendering.internal.event.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(List params) {
        boolean zA;
        Intrinsics.checkNotNullParameter(params, "params");
        Object orNull = CollectionsKt.getOrNull(params, 0);
        if (!(orNull instanceof EventType)) {
            return false;
        }
        boolean z = true;
        Object orNull2 = CollectionsKt.getOrNull(params, 1);
        if (!(orNull2 instanceof Integer) || !d.contains(orNull)) {
            return false;
        }
        Function0 function0 = this.b;
        Integer num = function0 != null ? (Integer) function0.invoke() : null;
        if (num == null) {
            zA = false;
        } else {
            Integer num2 = num.intValue() != -1 ? num : null;
            if (num2 != null) {
                zA = this.f10938a.a(num2.intValue());
            }
        }
        boolean zA2 = this.f10938a.a(((Number) orNull2).intValue());
        if (!zA && !zA2) {
            z = false;
        }
        io.bidmachine.rendering.internal.k.b("AdAnimationEventInterceptor", "Intercept result=" + z + "; eventType=" + orNull + "; viewId=" + orNull2, new Object[0]);
        return z;
    }
}
