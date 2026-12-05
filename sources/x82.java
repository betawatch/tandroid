// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw3 b;

    public /* synthetic */ x82(dw3 dw3Var, byte b) {
        this.a = b;
        this.b = dw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dw3 dw3Var = this.b;
        switch (b) {
            case 0:
                cw3 cw3Var = dw3Var.d;
                cw3Var.requestFocus();
                pl.G3(cw3Var);
                break;
            default:
                pl.v1(dw3Var.d);
                break;
        }
    }
}
