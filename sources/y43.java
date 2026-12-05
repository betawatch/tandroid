// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class y43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f43 b;
    public final /* synthetic */ qy4 c;

    public /* synthetic */ y43(f43 f43Var, qy4 qy4Var, byte b) {
        this.a = b;
        this.b = f43Var;
        this.c = qy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        f43 f43Var = this.b;
        switch (b) {
            case 0:
                f43Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new py4("No provider data returned", (byte) 2);
                }
                f43Var.a(obj);
                break;
            default:
                f43Var.a(obj);
                break;
        }
    }
}
