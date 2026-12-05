// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f51 b;

    public /* synthetic */ y41(f51 f51Var, byte b) {
        this.a = b;
        this.b = f51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f51 f51Var = this.b;
        switch (b) {
            case 0:
                f51Var.j0();
                break;
            case 1:
                f51Var.n0();
                break;
            default:
                y41 y41Var = f51Var.e;
                pl.r(y41Var);
                pl.f3(y41Var, 5000L);
                break;
        }
    }
}
