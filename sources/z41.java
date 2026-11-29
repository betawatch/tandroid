// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g51 b;

    public /* synthetic */ z41(g51 g51Var, byte b) {
        this.a = b;
        this.b = g51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g51 g51Var = this.b;
        switch (b) {
            case 0:
                g51Var.j0();
                break;
            case 1:
                g51Var.n0();
                break;
            default:
                z41 z41Var = g51Var.e;
                hm.r(z41Var);
                hm.d3(z41Var, 5000L);
                break;
        }
    }
}
