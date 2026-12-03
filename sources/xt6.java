// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ xt6(iw6 iw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                iw6Var.x0[z ? 1 : 0] = false;
                iw6Var.y0[z ? 1 : 0] = true;
                iw6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
