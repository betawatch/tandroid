// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf3 implements cg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ yf3(bg3 bg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = bg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // cg3
    public final ScheduledFuture a(vu2 vu2Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        bg3 bg3Var = this.b;
        switch (b) {
            case 0:
                return bg3Var.b.scheduleAtFixedRate(new zf3(bg3Var, runnable, vu2Var, (byte) 0), this.d, this.e, this.f);
            default:
                return bg3Var.b.scheduleWithFixedDelay(new zf3(bg3Var, runnable, vu2Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
