// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yl0 extends c2 {
    public final Thread e;
    public final i74 f;

    public yl0(tz2 tz2Var, Thread thread, i74 i74Var) {
        super(tz2Var, true);
        this.e = thread;
        this.f = i74Var;
    }

    @Override // j16
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (hx5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
