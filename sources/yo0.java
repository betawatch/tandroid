// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip0 b;

    public /* synthetic */ yo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ip0Var.F0(countDownLatch, null);
                ip0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                es7.f(ip0Var.T).d(new yo0(ip0Var, (byte) 4));
                break;
            case 2:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                break;
            case 3:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                break;
            default:
                ol.d3(new yo0(ip0Var, b2));
                break;
        }
    }
}
