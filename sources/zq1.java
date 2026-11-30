// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar1 b;

    public /* synthetic */ zq1(ar1 ar1Var, byte b) {
        this.a = b;
        this.b = ar1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar1 ar1Var = this.b;
        switch (b) {
            case 0:
                ar1Var.W = null;
                cv1 cv1Var = ar1Var.X;
                if (cv1Var.ga != -1) {
                    cv1Var.getNotificationCenter().j(cv1Var.ga);
                    cv1Var.ga = -1;
                }
                if (g11.a) {
                    ed4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                ar1Var.W = null;
                cv1 cv1Var2 = ar1Var.X;
                if (cv1Var2.ga != -1) {
                    cv1Var2.getNotificationCenter().j(cv1Var2.ga);
                    cv1Var2.ga = -1;
                }
                if (g11.a) {
                    ed4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
