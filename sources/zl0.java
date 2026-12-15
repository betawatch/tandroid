// default package

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zl0 extends c2 {
    public final Thread e;
    public final y74 f;

    public zl0(d03 d03Var, Thread thread, y74 y74Var) {
        super(d03Var, true);
        this.e = thread;
        this.f = y74Var;
    }

    @Override // i26
    public final void f(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.e;
        if (gy5.a(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
