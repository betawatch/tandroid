// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc4 b;

    public /* synthetic */ xb4(hc4 hc4Var, byte b) {
        this.a = b;
        this.b = hc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc4 hc4Var = this.b;
        switch (b) {
            case 0:
                hc4Var.v();
                break;
            default:
                hc4Var.requestLayout();
                break;
        }
    }
}
