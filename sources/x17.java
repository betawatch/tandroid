// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class x17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o27 b;

    public /* synthetic */ x17(o27 o27Var, byte b) {
        this.a = b;
        this.b = o27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                o27Var.m0(new x17(o27Var, (byte) 1));
                break;
            default:
                o27Var.p0();
                break;
        }
    }
}
