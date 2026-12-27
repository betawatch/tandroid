// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class woh extends nnh implements RunnableFuture {
    public volatile rae n;

    public woh(Callable callable) {
        this.n = new rae(this, callable);
    }

    @Override // nnh
    public final String a() {
        rae raeVar = this.n;
        return raeVar != null ? qz6.n("task=[", raeVar.toString(), "]") : super.a();
    }

    @Override // nnh
    public final void d() {
        rae raeVar;
        Object obj = this.a;
        if ((obj instanceof fnh) && ((fnh) obj).a && (raeVar = this.n) != null) {
            px pxVar = rae.h;
            px pxVar2 = rae.f;
            Runnable runnable = (Runnable) raeVar.get();
            if (runnable instanceof Thread) {
                boh bohVar = new boh(raeVar);
                bohVar.setExclusiveOwnerThread(Thread.currentThread());
                if (raeVar.compareAndSet(runnable, bohVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) raeVar.getAndSet(pxVar2)) == pxVar) {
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
        rae raeVar = this.n;
        if (raeVar != null) {
            raeVar.run();
        }
        this.n = null;
    }
}
