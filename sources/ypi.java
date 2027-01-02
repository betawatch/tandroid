// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ypi extends lpi implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public ypi(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // lpi, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        b3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        cqi cqiVar = new cqi(Executors.callable(runnable, null));
        return new npi(cqiVar, this.b.schedule(cqiVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        xpi xpiVar = new xpi(runnable);
        return new npi(xpiVar, this.b.scheduleAtFixedRate(xpiVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        xpi xpiVar = new xpi(runnable);
        return new npi(xpiVar, this.b.scheduleWithFixedDelay(xpiVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        cqi cqiVar = new cqi(callable);
        return new npi(cqiVar, this.b.schedule(cqiVar, j, timeUnit));
    }
}
