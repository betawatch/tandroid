// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zl0 extends c2 {
    public final Thread e;
    public final h74 f;

    public zl0(qz2 qz2Var, Thread thread, h74 h74Var) {
        super(qz2Var, true);
        this.e = thread;
        this.f = h74Var;
    }

    @Override // h16
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (fx5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
