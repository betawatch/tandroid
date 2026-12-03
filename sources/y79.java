// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp0 b;
    public final /* synthetic */ o79 c;

    public /* synthetic */ y79(hp0 hp0Var, o79 o79Var, byte b) {
        this.a = b;
        this.b = hp0Var;
        this.c = o79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o79 o79Var = this.c;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y79(hp0Var, o79Var, (byte) 1));
                break;
            default:
                hp0Var.removeView(o79Var);
                break;
        }
    }
}
