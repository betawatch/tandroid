// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr0 b;

    public /* synthetic */ wq0(fr0 fr0Var, byte b) {
        this.a = b;
        this.b = fr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        fr0 fr0Var = this.b;
        switch (b) {
            case 0:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                fr0Var.N0(countDownLatch, null);
                fr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                q28.f(fr0Var.W).d(new wq0(fr0Var, (byte) 4));
                break;
            case 2:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                break;
            case 3:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                break;
            default:
                an.h3(new wq0(fr0Var, b2));
                break;
        }
    }
}
