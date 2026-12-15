// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ysf extends prf implements RunnableFuture {
    public volatile sgc n;

    public ysf(Callable callable) {
        this.n = new sgc(this, callable);
    }

    @Override // prf
    public final String a() {
        sgc sgcVar = this.n;
        return sgcVar != null ? jo4.x("task=[", sgcVar.toString(), "]") : super.a();
    }

    @Override // prf
    public final void d() {
        sgc sgcVar;
        Object obj = this.a;
        if ((obj instanceof hrf) && ((hrf) obj).a && (sgcVar = this.n) != null) {
            pw pwVar = sgc.h;
            pw pwVar2 = sgc.f;
            Runnable runnable = (Runnable) sgcVar.get();
            if (runnable instanceof Thread) {
                dsf dsfVar = new dsf(sgcVar);
                dsfVar.setExclusiveOwnerThread(Thread.currentThread());
                if (sgcVar.compareAndSet(runnable, dsfVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) sgcVar.getAndSet(pwVar2)) == pwVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) sgcVar.getAndSet(pwVar2)) == pwVar) {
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
        sgc sgcVar = this.n;
        if (sgcVar != null) {
            sgcVar.run();
        }
        this.n = null;
    }
}
