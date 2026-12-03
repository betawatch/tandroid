// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xe0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xe0(kx4 kx4Var, Object obj, byte b) {
        this.a = b;
        this.b = kx4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        kx4 kx4Var = this.b;
        switch (b) {
            case 0:
                if (kx4Var.a == 0) {
                    kx4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = kx4Var.a - 1;
                kx4Var.a = i;
                if (i == 0) {
                    kx4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
