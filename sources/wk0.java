// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ z47 d;

    public /* synthetic */ wk0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, z47 z47Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = z47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z47 z47Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && z47Var != null) {
                    z47Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && z47Var != null) {
                    z47Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && z47Var != null) {
                    z47Var.run();
                    break;
                }
                break;
        }
    }
}
