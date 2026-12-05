// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq7 b;

    public /* synthetic */ yp7(eq7 eq7Var, byte b) {
        this.a = b;
        this.b = eq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq7 eq7Var = this.b;
        switch (b) {
            case 0:
                pl.v1(eq7Var.h1);
                break;
            default:
                pl.G3(eq7Var.i1.getEditText());
                break;
        }
    }
}
