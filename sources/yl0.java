// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yl0 extends c2 {
    public final Thread e;
    public final v74 f;

    public yl0(a03 a03Var, Thread thread, v74 v74Var) {
        super(a03Var, true);
        this.e = thread;
        this.f = v74Var;
    }

    @Override // t26
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (ry5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
