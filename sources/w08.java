// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;

    public /* synthetic */ w08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.c0();
                break;
            default:
                y08Var.b0();
                break;
        }
    }
}
