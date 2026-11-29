// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zkf extends mkf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public zkf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // mkf, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        a3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        dlf dlfVar = new dlf(Executors.callable(runnable, null));
        return new okf(dlfVar, this.b.schedule(dlfVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ykf ykfVar = new ykf(runnable);
        return new okf(ykfVar, this.b.scheduleAtFixedRate(ykfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ykf ykfVar = new ykf(runnable);
        return new okf(ykfVar, this.b.scheduleWithFixedDelay(ykfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        dlf dlfVar = new dlf(callable);
        return new okf(dlfVar, this.b.schedule(dlfVar, j, timeUnit));
    }
}
