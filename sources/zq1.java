// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                if (cv1Var.fa != -1) {
                    cv1Var.getNotificationCenter().j(cv1Var.fa);
                    cv1Var.fa = -1;
                }
                if (g11.a) {
                    yc4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                ar1Var.W = null;
                cv1 cv1Var2 = ar1Var.X;
                if (cv1Var2.fa != -1) {
                    cv1Var2.getNotificationCenter().j(cv1Var2.fa);
                    cv1Var2.fa = -1;
                }
                if (g11.a) {
                    yc4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
