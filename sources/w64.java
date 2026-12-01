// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w64 extends v64 implements cf3 {
    public final Executor c;

    public w64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // cf3
    public final lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(qxbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
                if (hy5Var != null) {
                    hy5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new kq3(scheduledFuture) : gc3.w.a(j, qxbVar, qy2Var);
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            dwd dwdVar = new dwd(this, jb1Var, (byte) 8);
            qy2 qy2Var = jb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(dwdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
                if (hy5Var != null) {
                    hy5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            jb1Var.v(new eb1(scheduledFuture, (byte) 0));
        } else {
            gc3.w.b(j, jb1Var);
        }
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            hy5 hy5Var = (hy5) qy2Var.get(qi5.c);
            if (hy5Var != null) {
                hy5Var.cancel(cancellationException);
            }
            wd3 wd3Var = iq3.a;
            wc3.c.c(qy2Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w64) && ((w64) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // ty2
    public final String toString() {
        return this.c.toString();
    }
}
