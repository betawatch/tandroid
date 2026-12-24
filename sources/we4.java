// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class we4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ we4(ef4 ef4Var, int i, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                sf4 sf4Var = ef4Var.h0;
                if (sf4Var != null) {
                    sf4Var.b(ef4Var, i);
                }
                ef4Var.g();
                break;
            case 1:
                ef4Var.G0.add(Integer.valueOf(i));
                break;
            case 2:
                ef4Var.G0.remove(Integer.valueOf(i));
                break;
            default:
                ef4Var.G0.remove(Integer.valueOf(i));
                break;
        }
    }
}
