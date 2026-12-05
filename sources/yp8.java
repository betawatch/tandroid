// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq8 b;

    public /* synthetic */ yp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                bq8Var.a(true);
                break;
            default:
                bq8Var.d();
                break;
        }
    }
}
