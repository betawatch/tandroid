// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ lw6 d;

    public /* synthetic */ zi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, lw6 lw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = lw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lw6 lw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lw6Var != null) {
                    lw6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lw6Var != null) {
                    lw6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && lw6Var != null) {
                    lw6Var.run();
                    break;
                }
                break;
        }
    }
}
