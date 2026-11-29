// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr1 b;

    public /* synthetic */ xr1(yr1 yr1Var, byte b) {
        this.a = b;
        this.b = yr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yr1 yr1Var = this.b;
        switch (b) {
            case 0:
                yr1Var.W = null;
                zv1 zv1Var = yr1Var.X;
                if (zv1Var.fa != -1) {
                    zv1Var.getNotificationCenter().j(zv1Var.fa);
                    zv1Var.fa = -1;
                }
                if (f21.a) {
                    fd4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                yr1Var.W = null;
                zv1 zv1Var2 = yr1Var.X;
                if (zv1Var2.fa != -1) {
                    zv1Var2.getNotificationCenter().j(zv1Var2.fa);
                    zv1Var2.fa = -1;
                }
                if (f21.a) {
                    fd4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
