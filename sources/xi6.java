// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm6 b;

    public /* synthetic */ xi6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                dm6Var.b[dm6Var.a].e();
                dm6Var.y1(true, true);
                break;
            default:
                dm6Var.m0 = true;
                if (dm6Var.a != 0) {
                    dm6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
