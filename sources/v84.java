// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v84 extends u84 implements gh3 {
    public final Executor c;

    public v84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // gh3
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(tneVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h26 h26Var = (h26) hz2Var.get(gn7.b);
                if (h26Var != null) {
                    h26Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new ss3(scheduledFuture) : pd3.w.a(j, tneVar, hz2Var);
    }

    @Override // gh3
    public final void b(long j, lc1 lc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            zng zngVar = new zng(this, lc1Var, (byte) 8);
            hz2 hz2Var = lc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(zngVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h26 h26Var = (h26) hz2Var.get(gn7.b);
                if (h26Var != null) {
                    h26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            lc1Var.v(new gc1(scheduledFuture, (byte) 0));
        } else {
            pd3.w.b(j, lc1Var);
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

    @Override // kz2
    public final void d(hz2 hz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            h26 h26Var = (h26) hz2Var.get(gn7.b);
            if (h26Var != null) {
                h26Var.cancel(cancellationException);
            }
            jf3 jf3Var = qs3.a;
            he3.c.d(hz2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v84) && ((v84) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // kz2
    public final String toString() {
        return this.c.toString();
    }
}
