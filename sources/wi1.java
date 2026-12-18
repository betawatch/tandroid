// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi1 b;

    public /* synthetic */ wi1(zi1 zi1Var, byte b) {
        this.a = b;
        this.b = zi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zi1 zi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                zi1Var.a(countDownLatch, null);
                zi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cm.f3(new wi1(zi1Var, (byte) 3));
                break;
            case 1:
                zi1Var.K = false;
                zi1Var.d(true);
                break;
            case 2:
                zi1Var.K = false;
                zi1Var.d(true);
                break;
            default:
                zi1Var.K = false;
                zi1Var.d(true);
                break;
        }
    }
}
