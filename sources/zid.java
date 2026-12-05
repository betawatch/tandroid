// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zid {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public zid(c10 c10Var) {
        this.e = c10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
