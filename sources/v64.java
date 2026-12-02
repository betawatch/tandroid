// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class v64 extends u64 implements cf3 {
    public final Executor c;

    public v64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // cf3
    public final kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(sxbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
                if (gy5Var != null) {
                    gy5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new jq3(scheduledFuture) : gc3.w.a(j, sxbVar, qy2Var);
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            ewd ewdVar = new ewd(this, jb1Var, (byte) 8);
            qy2 qy2Var = jb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ewdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
                if (gy5Var != null) {
                    gy5Var.cancel(cancellationException);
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
            gy5 gy5Var = (gy5) qy2Var.get(pi5.c);
            if (gy5Var != null) {
                gy5Var.cancel(cancellationException);
            }
            wd3 wd3Var = hq3.a;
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
        return (obj instanceof v64) && ((v64) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // ty2
    public final String toString() {
        return this.c.toString();
    }
}
