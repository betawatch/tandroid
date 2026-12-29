// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w84 extends v84 implements hh3 {
    public final Executor c;

    public w84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // hh3
    public final us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(uqeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                i26 i26Var = (i26) jz2Var.get(lo7.b);
                if (i26Var != null) {
                    i26Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new ts3(scheduledFuture) : qd3.w.a(j, uqeVar, jz2Var);
    }

    @Override // hh3
    public final void b(long j, mc1 mc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            trg trgVar = new trg(this, mc1Var, (byte) 8);
            jz2 jz2Var = mc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(trgVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                i26 i26Var = (i26) jz2Var.get(lo7.b);
                if (i26Var != null) {
                    i26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            mc1Var.v(new hc1(scheduledFuture, (byte) 0));
        } else {
            qd3.w.b(j, mc1Var);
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

    @Override // mz2
    public final void d(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            i26 i26Var = (i26) jz2Var.get(lo7.b);
            if (i26Var != null) {
                i26Var.cancel(cancellationException);
            }
            kf3 kf3Var = rs3.a;
            ie3.c.d(jz2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w84) && ((w84) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // mz2
    public final String toString() {
        return this.c.toString();
    }
}
