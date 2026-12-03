// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw4 b;

    public /* synthetic */ zv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                if (aw4Var.d.K == aw4Var) {
                    aw4Var.d.a0 = false;
                    aw4Var.d.b0 = null;
                    aw4Var.d.h();
                    break;
                }
                break;
            default:
                if (aw4Var.d.K == aw4Var && !aw4Var.b) {
                    aw4Var.d.a0 = true;
                    Runnable runnable = aw4Var.d.b0;
                    aw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
