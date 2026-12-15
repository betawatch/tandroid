// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm6 b;

    public /* synthetic */ wm6(xm6 xm6Var, byte b) {
        this.a = b;
        this.b = xm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm6 xm6Var = this.b;
        switch (b) {
            case 0:
                ym6 ym6Var = xm6Var.d;
                if (xm6Var.b) {
                    boolean z = ym6Var.M;
                    eb9 eb9Var = ym6Var.L;
                    oj1 oj1Var = ym6Var.n;
                    if (z && System.currentTimeMillis() - xm6Var.a >= 10000) {
                        oj1Var.setAnimation(eb9Var);
                        eb9Var.J(0, false, false);
                        eb9Var.u0 = new wm6(xm6Var, (byte) 1);
                        oj1Var.d();
                        xm6Var.a = System.currentTimeMillis();
                    }
                    oj1Var.postDelayed(xm6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                bm.f3(new wm6(xm6Var, (byte) 2));
                break;
            default:
                ym6 ym6Var2 = xm6Var.d;
                eb9 eb9Var2 = ym6Var2.K;
                eb9Var2.J(0, false, false);
                ym6Var2.n.setAnimation(eb9Var2);
                break;
        }
    }
}
