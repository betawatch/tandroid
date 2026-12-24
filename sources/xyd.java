// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xyd {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public xyd(q20 q20Var) {
        this.e = q20Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
