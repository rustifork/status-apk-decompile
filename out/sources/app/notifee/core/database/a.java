package app.notifee.core.database;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;
import n.o.t.i.f.e.e.s;
import n.o.t.i.f.e.e.u;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f4248a;

    public a(Context context) {
        this.f4248a = NotifeeCoreDatabase.a(context).a();
    }

    public static a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (b == null) {
                b = new a(context);
            }
            aVar = b;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(u uVar) {
        this.f4248a.a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        this.f4248a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u d(String str) throws Exception {
        return this.f4248a.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.f4248a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List d() throws Exception {
        return this.f4248a.a();
    }

    public ListenableFuture<u> b(final String str) {
        return NotifeeCoreDatabase.b.submit(new Callable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.d(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List b(Boolean bool) throws Exception {
        return this.f4248a.a(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(u uVar) {
        this.f4248a.b(uVar);
    }

    public void d(final u uVar) {
        NotifeeCoreDatabase.b.execute(new Runnable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(uVar);
            }
        });
    }

    public ListenableFuture<List<u>> b() {
        return NotifeeCoreDatabase.b.submit(new Callable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) {
        this.f4248a.a((List<String>) list);
    }

    public void a(final u uVar) {
        NotifeeCoreDatabase.b.execute(new Runnable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(uVar);
            }
        });
    }

    public ListenableFuture<List<u>> a(final Boolean bool) {
        return NotifeeCoreDatabase.b.submit(new Callable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.b(bool);
            }
        });
    }

    public void a(final String str) {
        NotifeeCoreDatabase.b.execute(new Runnable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(str);
            }
        });
    }

    public void a(final List<String> list) {
        NotifeeCoreDatabase.b.execute(new Runnable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(list);
            }
        });
    }

    public void a() {
        NotifeeCoreDatabase.b.execute(new Runnable() { // from class: app.notifee.core.database.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }
}
