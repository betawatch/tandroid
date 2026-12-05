// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;

    public /* synthetic */ vm7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                cn7Var.dismiss();
                break;
            case 1:
                cn7Var.W0(true, false);
                break;
            default:
                cn7Var.W0(true, false);
                break;
        }
    }
}
