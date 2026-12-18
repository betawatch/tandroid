// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs1 b;

    public /* synthetic */ ys1(zs1 zs1Var, byte b) {
        this.a = b;
        this.b = zs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zs1 zs1Var = this.b;
        switch (b) {
            case 0:
                zs1Var.W = null;
                zw1 zw1Var = zs1Var.X;
                if (zw1Var.na != -1) {
                    zw1Var.getNotificationCenter().j(zw1Var.na);
                    zw1Var.na = -1;
                }
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                zs1Var.W = null;
                zw1 zw1Var2 = zs1Var.X;
                if (zw1Var2.na != -1) {
                    zw1Var2.getNotificationCenter().j(zw1Var2.na);
                    zw1Var2.na = -1;
                }
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
