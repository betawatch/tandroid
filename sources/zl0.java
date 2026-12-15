// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zl0 extends c2 {
    public final Thread e;
    public final v74 f;

    public zl0(d03 d03Var, Thread thread, v74 v74Var) {
        super(d03Var, true);
        this.e = thread;
        this.f = v74Var;
    }

    @Override // d26
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (by5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
