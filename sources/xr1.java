// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                bw1 bw1Var = yr1Var.X;
                if (bw1Var.ga != -1) {
                    bw1Var.getNotificationCenter().j(bw1Var.ga);
                    bw1Var.ga = -1;
                }
                if (d21.a) {
                    ue4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                yr1Var.W = null;
                bw1 bw1Var2 = yr1Var.X;
                if (bw1Var2.ga != -1) {
                    bw1Var2.getNotificationCenter().j(bw1Var2.ga);
                    bw1Var2.ga = -1;
                }
                if (d21.a) {
                    ue4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
