// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x74 extends w74 implements eg3 {
    public final Executor c;

    public x74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // eg3
    public final nr3 a(long j, w0c w0cVar, qz2 qz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(w0cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                t06 t06Var = (t06) qz2Var.get(cl5.c);
                if (t06Var != null) {
                    t06Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new mr3(scheduledFuture) : id3.w.a(j, w0cVar, qz2Var);
    }

    @Override // eg3
    public final void b(long j, gc1 gc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            jzd jzdVar = new jzd(this, gc1Var, (byte) 8);
            qz2 qz2Var = gc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(jzdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                t06 t06Var = (t06) qz2Var.get(cl5.c);
                if (t06Var != null) {
                    t06Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            gc1Var.v(new bc1(scheduledFuture, (byte) 0));
        } else {
            id3.w.b(j, gc1Var);
        }
    }

    @Override // tz2
    public final void c(qz2 qz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            t06 t06Var = (t06) qz2Var.get(cl5.c);
            if (t06Var != null) {
                t06Var.cancel(cancellationException);
            }
            ye3 ye3Var = kr3.a;
            yd3.c.c(qz2Var, runnable);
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
        return (obj instanceof x74) && ((x74) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // tz2
    public final String toString() {
        return this.c.toString();
    }
}
