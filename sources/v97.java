// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;

    public /* synthetic */ v97(w97 w97Var, byte b) {
        this.a = b;
        this.b = w97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                if (w97Var.W != -1) {
                    rt7.f(w97Var.Y.d0.x).j(w97Var.W);
                    w97Var.W = -1;
                    break;
                }
                break;
            case 1:
                w97Var.Y.i();
                break;
            default:
                if (w97Var.W != -1) {
                    rt7.f(w97Var.Y.d0.x).j(w97Var.W);
                    w97Var.W = -1;
                    break;
                }
                break;
        }
    }
}
