// default package

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yii extends phi implements RunnableFuture {
    public volatile c5f n;

    public yii(Callable callable) {
        this.n = new c5f(this, callable);
    }

    @Override // phi
    public final String a() {
        c5f c5fVar = this.n;
        return c5fVar != null ? zt6.o("task=[", c5fVar.toString(), "]") : super.a();
    }

    @Override // phi
    public final void d() {
        c5f c5fVar;
        Object obj = this.a;
        if ((obj instanceof hhi) && ((hhi) obj).a && (c5fVar = this.n) != null) {
            bx bxVar = c5f.h;
            bx bxVar2 = c5f.f;
            Runnable runnable = (Runnable) c5fVar.get();
            if (runnable instanceof Thread) {
                dii diiVar = new dii(c5fVar);
                diiVar.setExclusiveOwnerThread(Thread.currentThread());
                if (c5fVar.compareAndSet(runnable, diiVar)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) c5fVar.getAndSet(bxVar2)) == bxVar) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) c5fVar.getAndSet(bxVar2)) == bxVar) {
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
        c5f c5fVar = this.n;
        if (c5fVar != null) {
            c5fVar.run();
        }
        this.n = null;
    }
}
