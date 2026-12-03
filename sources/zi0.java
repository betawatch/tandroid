// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ bw6 d;

    public /* synthetic */ zi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, bw6 bw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = bw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw6 bw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    break;
                }
                break;
        }
    }
}
