package com.amazon.a.a.n.c;

/* JADX INFO: compiled from: AbstractTaskWorkflowAwareTask.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f4350a;

    @Override // com.amazon.a.a.n.c.c
    public final void a(b bVar) {
        com.amazon.a.a.o.a.a.a((Object) bVar, "workflow");
        com.amazon.a.a.o.a.a.c(this.f4350a, "workflow instance can only be set once");
        this.f4350a = bVar;
    }

    protected final boolean m() {
        return this.f4350a != null;
    }

    protected final void n() {
        com.amazon.a.a.o.a.a.a(m(), "task is no a workflow child");
        this.f4350a.d();
    }
}
