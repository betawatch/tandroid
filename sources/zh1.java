// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci1 b;

    public /* synthetic */ zh1(ci1 ci1Var, byte b) {
        this.a = b;
        this.b = ci1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci1 ci1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ci1Var.a(countDownLatch, null);
                ci1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                am.f3(new zh1(ci1Var, (byte) 3));
                break;
            case 1:
                ci1Var.H = false;
                ci1Var.d(true);
                break;
            case 2:
                ci1Var.H = false;
                ci1Var.d(true);
                break;
            default:
                ci1Var.H = false;
                ci1Var.d(true);
                break;
        }
    }
}
