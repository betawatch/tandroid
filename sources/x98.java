// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia8 b;

    public /* synthetic */ x98(ia8 ia8Var, byte b) {
        this.a = b;
        this.b = ia8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ia8 ia8Var = this.b;
        switch (b) {
            case 0:
                if (ia8Var.H) {
                    ia8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                ia8Var.h();
                break;
            default:
                int i = ia8.r0;
                ia8Var.h();
                break;
        }
    }
}
