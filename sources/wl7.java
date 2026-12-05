// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl7 b;

    public /* synthetic */ wl7(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.z();
                break;
            case 1:
                yl7Var.a();
                break;
            default:
                yl7Var.o(true);
                break;
        }
    }
}
