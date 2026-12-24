// default package

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zv3 implements aw3 {
    public final ScheduledFuture a;

    public zv3(ScheduledFuture scheduledFuture) {
        this.a = scheduledFuture;
    }

    @Override // aw3
    public final void dispose() {
        this.a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
