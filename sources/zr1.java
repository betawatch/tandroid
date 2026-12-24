// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as1 b;

    public /* synthetic */ zr1(as1 as1Var, byte b) {
        this.a = b;
        this.b = as1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        as1 as1Var = this.b;
        switch (b) {
            case 0:
                as1Var.W = null;
                zv1 zv1Var = as1Var.X;
                if (zv1Var.la != -1) {
                    zv1Var.getNotificationCenter().j(zv1Var.la);
                    zv1Var.la = -1;
                }
                if (l21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
            default:
                as1Var.W = null;
                zv1 zv1Var2 = as1Var.X;
                if (zv1Var2.la != -1) {
                    zv1Var2.getNotificationCenter().j(zv1Var2.la);
                    zv1Var2.la = -1;
                }
                if (l21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    break;
                }
                break;
        }
    }
}
