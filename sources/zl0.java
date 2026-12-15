// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zl0 extends c2 {
    public final Thread e;
    public final x74 f;

    public zl0(d03 d03Var, Thread thread, x74 x74Var) {
        super(d03Var, true);
        this.e = thread;
        this.f = x74Var;
    }

    @Override // f26
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (dy5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
