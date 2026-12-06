// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs8 b;

    public /* synthetic */ zr8(gs8 gs8Var, byte b) {
        this.a = b;
        this.b = gs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gs8 gs8Var = this.b;
        switch (b) {
            case 0:
                q11.u(gs8Var.getContext(), "https://" + qh7.s1(gs8Var.P1).P2 + "/nft/" + gs8Var.u2.slug);
                break;
            case 1:
                try {
                    gs8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                gs8Var.f2.c(gs8Var.B2);
                break;
            default:
                gs8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
