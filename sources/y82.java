// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw3 b;

    public /* synthetic */ y82(cw3 cw3Var, byte b) {
        this.a = b;
        this.b = cw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cw3 cw3Var = this.b;
        switch (b) {
            case 0:
                bw3 bw3Var = cw3Var.d;
                bw3Var.requestFocus();
                pl.G3(bw3Var);
                break;
            default:
                pl.v1(cw3Var.d);
                break;
        }
    }
}
