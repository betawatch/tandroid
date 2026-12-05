// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xe0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xe0(sx4 sx4Var, Object obj, byte b) {
        this.a = b;
        this.b = sx4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                if (sx4Var.a == 0) {
                    sx4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = sx4Var.a - 1;
                sx4Var.a = i;
                if (i == 0) {
                    sx4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
