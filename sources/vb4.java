// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic4 b;

    public /* synthetic */ vb4(ic4 ic4Var, byte b) {
        this.a = b;
        this.b = ic4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.b;
        switch (b) {
            case 0:
                ic4Var.C();
                break;
            default:
                ic4Var.requestLayout();
                break;
        }
    }
}
