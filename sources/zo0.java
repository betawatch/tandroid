// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                es7.f(jp0Var.T).d(new zo0(jp0Var, (byte) 4));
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
