// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm3 b;

    public /* synthetic */ vl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                for (ql3 ql3Var : cm3Var.S.f0) {
                    ((g96) ql3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                cm3Var.K();
                break;
        }
    }
}
