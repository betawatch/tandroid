// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class z43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f43 b;
    public final /* synthetic */ iy4 c;

    public /* synthetic */ z43(f43 f43Var, iy4 iy4Var, byte b) {
        this.a = b;
        this.b = f43Var;
        this.c = iy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        f43 f43Var = this.b;
        switch (b) {
            case 0:
                f43Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new hy4("No provider data returned", (byte) 2);
                }
                f43Var.a(obj);
                break;
            default:
                f43Var.a(obj);
                break;
        }
    }
}
