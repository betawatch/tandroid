// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class yi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ zv6 d;

    public /* synthetic */ yi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, zv6 zv6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = zv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv6 zv6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && zv6Var != null) {
                    zv6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && zv6Var != null) {
                    zv6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && zv6Var != null) {
                    zv6Var.run();
                    break;
                }
                break;
        }
    }
}
