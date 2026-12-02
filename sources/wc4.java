// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class wc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wc4(ed4 ed4Var, int i, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                sd4 sd4Var = ed4Var.g0;
                if (sd4Var != null) {
                    sd4Var.b(ed4Var, i);
                }
                ed4Var.g();
                break;
            case 1:
                ed4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                ed4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                ed4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
