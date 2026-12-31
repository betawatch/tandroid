// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v64 extends u64 implements qf3 {
    public final Executor c;

    public v64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // qf3
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(rzeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
                if (xy5Var != null) {
                    xy5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new dr3(scheduledFuture) : bc3.w.a(j, rzeVar, ux2Var);
    }

    @Override // qf3
    public final void b(long j, xb1 xb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            hzg hzgVar = new hzg(this, xb1Var, (byte) 8);
            ux2 ux2Var = xb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(hzgVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
                if (xy5Var != null) {
                    xy5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xb1Var.v(new sb1(scheduledFuture, (byte) 0));
        } else {
            bc3.w.b(j, xb1Var);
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

    @Override // xx2
    public final void d(ux2 ux2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
            if (xy5Var != null) {
                xy5Var.cancel(cancellationException);
            }
            sd3 sd3Var = br3.a;
            rc3.c.d(ux2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v64) && ((v64) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // xx2
    public final String toString() {
        return this.c.toString();
    }
}
