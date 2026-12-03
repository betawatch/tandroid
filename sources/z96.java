// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ z96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                da6Var.b();
                break;
            default:
                da6Var.c();
                break;
        }
    }
}
