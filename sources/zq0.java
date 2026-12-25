// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr0 b;

    public /* synthetic */ zq0(jr0 jr0Var, byte b) {
        this.a = b;
        this.b = jr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jr0 jr0Var = this.b;
        switch (b) {
            case 0:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                jr0Var.N0(countDownLatch, null);
                jr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                v28.f(jr0Var.W).d(new zq0(jr0Var, (byte) 4));
                break;
            case 2:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                break;
            case 3:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                break;
            default:
                cn.g3(new zq0(jr0Var, b2));
                break;
        }
    }
}
