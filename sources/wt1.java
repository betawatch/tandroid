// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt1 b;

    public /* synthetic */ wt1(xt1 xt1Var, byte b) {
        this.a = b;
        this.b = xt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xt1 xt1Var = this.b;
        switch (b) {
            case 0:
                xt1Var.W = null;
                yx1 yx1Var = xt1Var.X;
                if (yx1Var.pa != -1) {
                    yx1Var.getNotificationCenter().j(yx1Var.pa);
                    yx1Var.pa = -1;
                }
                if (g41.a) {
                    tk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                xt1Var.W = null;
                yx1 yx1Var2 = xt1Var.X;
                if (yx1Var2.pa != -1) {
                    yx1Var2.getNotificationCenter().j(yx1Var2.pa);
                    yx1Var2.pa = -1;
                }
                if (g41.a) {
                    tk4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
