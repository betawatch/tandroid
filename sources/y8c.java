// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y8c extends do4 implements RunnableFuture {
    public volatile x8c n;

    public y8c(Callable callable) {
        this.n = new x8c(this, callable);
    }

    @Override // u2
    public final void d() {
        x8c x8cVar;
        Object obj = this.a;
        if ((obj instanceof i2) && ((i2) obj).a && (x8cVar = this.n) != null) {
            sv svVar = x8c.e;
            sv svVar2 = x8c.d;
            Runnable runnable = (Runnable) x8cVar.get();
            if (runnable instanceof Thread) {
                ts5 ts5Var = new ts5(x8cVar);
                ts5Var.a(Thread.currentThread());
                if (x8cVar.compareAndSet(runnable, ts5Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) x8cVar.getAndSet(svVar2)) == svVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.n = null;
    }

    @Override // u2
    public final String j() {
        x8c x8cVar = this.n;
        if (x8cVar == null) {
            return super.j();
        }
        return "task=[" + x8cVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        x8c x8cVar = this.n;
        if (x8cVar != null) {
            x8cVar.run();
        }
        this.n = null;
    }
}
