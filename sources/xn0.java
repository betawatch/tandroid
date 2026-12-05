// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo0 b;

    public /* synthetic */ xn0(bo0 bo0Var, byte b) {
        this.a = b;
        this.b = bo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bo0 bo0Var = this.b;
        switch (b) {
            case 0:
                bo0Var.dismiss();
                break;
            default:
                bo0Var.onBackPressed();
                break;
        }
    }
}
