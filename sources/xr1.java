// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    ve4.b("chatItemAnimator enable notifications");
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
                    ve4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
