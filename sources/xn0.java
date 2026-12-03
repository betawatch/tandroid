// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo0 b;

    public /* synthetic */ xn0(bo0 bo0Var, byte b) {
        this.a = b;
        this.b = bo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bo0 bo0Var = this.b;
        switch (b) {
            case 0:
                bo0Var.dismiss();
                break;
            default:
                bo0Var.onBackPressed();
                break;
        }
    }
}
