// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk8 b;

    public /* synthetic */ xj8(bk8 bk8Var, byte b) {
        this.a = b;
        this.b = bk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bk8 bk8Var = this.b;
        switch (b) {
            case 0:
                bk8Var.d();
                break;
            default:
                bk8Var.f();
                break;
        }
    }
}
