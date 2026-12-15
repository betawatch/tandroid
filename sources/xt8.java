// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu8 b;

    public /* synthetic */ xt8(eu8 eu8Var, byte b) {
        this.a = b;
        this.b = eu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eu8 eu8Var = this.b;
        switch (b) {
            case 0:
                v11.u(eu8Var.getContext(), "https://" + lj7.s1(eu8Var.P1).P2 + "/nft/" + eu8Var.u2.slug);
                break;
            case 1:
                try {
                    eu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                eu8Var.f2.c(eu8Var.B2);
                break;
            default:
                eu8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
