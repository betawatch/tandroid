// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr1 b;

    public /* synthetic */ yr1(zr1 zr1Var, byte b) {
        this.a = b;
        this.b = zr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr1 zr1Var = this.b;
        switch (b) {
            case 0:
                zr1Var.W = null;
                cw1 cw1Var = zr1Var.X;
                if (cw1Var.ga != -1) {
                    cw1Var.getNotificationCenter().j(cw1Var.ga);
                    cw1Var.ga = -1;
                }
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                zr1Var.W = null;
                cw1 cw1Var2 = zr1Var.X;
                if (cw1Var2.ga != -1) {
                    cw1Var2.getNotificationCenter().j(cw1Var2.ga);
                    cw1Var2.ga = -1;
                }
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
