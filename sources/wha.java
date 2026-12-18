// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g00 b;

    public /* synthetic */ wha(g00 g00Var, byte b) {
        this.a = b;
        this.b = g00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g00 g00Var = this.b;
        switch (b) {
            case 0:
                cm.H3(((zga) g00Var.j2).h);
                break;
            default:
                g00Var.requestFocus();
                break;
        }
    }
}
