// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ fc4 c;

    public /* synthetic */ vb4(String str, fc4 fc4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = fc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc4 fc4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                hc4 h = cc4.h(str);
                h.b();
                fc4 fc4Var2 = h.l;
                if (fc4Var2 != null && fc4Var2.c == fc4Var.c) {
                    h.l = null;
                }
                h.b.add(fc4Var);
                h.c();
                if (h.h) {
                    cc4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                hc4 h2 = cc4.h(str);
                h2.b();
                h2.l = fc4Var;
                h2.c();
                break;
        }
    }
}
