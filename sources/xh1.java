// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai1 b;

    public /* synthetic */ xh1(ai1 ai1Var, byte b) {
        this.a = b;
        this.b = ai1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai1 ai1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ai1Var.a(countDownLatch, null);
                ai1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ul.e3(new xh1(ai1Var, (byte) 3));
                break;
            case 1:
                ai1Var.H = false;
                ai1Var.d(true);
                break;
            case 2:
                ai1Var.H = false;
                ai1Var.d(true);
                break;
            default:
                ai1Var.H = false;
                ai1Var.d(true);
                break;
        }
    }
}
