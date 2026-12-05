// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea6 b;

    public /* synthetic */ x96(ea6 ea6Var, byte b) {
        this.a = b;
        this.b = ea6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                l11.u(ea6Var.getParentActivity(), ag6.M0(2131745828, null));
                break;
            case 1:
                ea6Var.r.d.requestFocus();
                pl.G3(ea6Var.r.d);
                break;
            default:
                ea6Var.r.d.clearFocus();
                pl.v1(ea6Var.r.d);
                break;
        }
    }
}
