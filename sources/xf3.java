// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xf3 implements bg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ xf3(ag3 ag3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ag3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // bg3
    public final ScheduledFuture a(uu2 uu2Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                return ag3Var.b.scheduleAtFixedRate(new yf3(ag3Var, runnable, uu2Var, (byte) 0), this.d, this.e, this.f);
            default:
                return ag3Var.b.scheduleWithFixedDelay(new yf3(ag3Var, runnable, uu2Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
