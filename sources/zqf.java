// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zqf extends qpf implements RunnableFuture {
    public volatile tec n;

    public zqf(Callable callable) {
        this.n = new tec(this, callable);
    }

    @Override // qpf
    public final String a() {
        tec tecVar = this.n;
        return tecVar != null ? bh4.y("task=[", tecVar.toString(), "]") : super.a();
    }

    @Override // qpf
    public final void d() {
        tec tecVar;
        Object obj = this.a;
        if ((obj instanceof ipf) && ((ipf) obj).a && (tecVar = this.n) != null) {
            pw pwVar = tec.h;
            pw pwVar2 = tec.f;
            Runnable runnable = (Runnable) tecVar.get();
            if (runnable instanceof Thread) {
                eqf eqfVar = new eqf(tecVar);
                eqfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (tecVar.compareAndSet(runnable, eqfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) tecVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) tecVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        tec tecVar = this.n;
        if (tecVar != null) {
            tecVar.run();
        }
        this.n = null;
    }
}
