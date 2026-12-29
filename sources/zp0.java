// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq0 b;

    public /* synthetic */ zp0(hq0 hq0Var, byte b) {
        this.a = b;
        this.b = hq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        hq0 hq0Var = this.b;
        switch (b) {
            case 0:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hq0Var.N0(countDownLatch, null);
                hq0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ex7.f(hq0Var.W).d(new zp0(hq0Var, (byte) 4));
                break;
            case 2:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                break;
            case 3:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                break;
            default:
                nm.h3(new zp0(hq0Var, b2));
                break;
        }
    }
}
