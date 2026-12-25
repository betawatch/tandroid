// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xv3 implements yv3 {
    public final ScheduledFuture a;

    public xv3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // yv3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
