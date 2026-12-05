// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;

    public /* synthetic */ zo0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                jp0Var.F0(countDownLatch, null);
                jp0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                rt7.f(jp0Var.T).d(new zo0(jp0Var, (byte) 4));
                break;
            case 2:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                break;
            case 3:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                break;
            default:
                pl.e3(new zo0(jp0Var, b2));
                break;
        }
    }
}
