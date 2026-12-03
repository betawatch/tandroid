// default package

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class yi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ AtomicInteger c;
    public final /* synthetic */ aw6 d;

    public /* synthetic */ yi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, aw6 aw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = aw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aw6 aw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    break;
                }
                break;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    break;
                }
                break;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    break;
                }
                break;
        }
    }
}
