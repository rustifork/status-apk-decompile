package n.o.t.i.f.e.e;

import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static final g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventBus f11309a = EventBus.builder().build();

    public static void a(Object obj) {
        b.f11309a.post(obj);
    }

    public static void b(Object obj) {
        b.f11309a.postSticky(obj);
    }

    public static void c(Object obj) {
        b.f11309a.register(obj);
    }
}
