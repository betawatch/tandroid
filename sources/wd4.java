// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ge4 c;

    public /* synthetic */ wd4(String str, ge4 ge4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ge4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ge4 ge4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ie4 h = de4.h(str);
                h.b();
                ge4 ge4Var2 = h.l;
                if (ge4Var2 != null && ge4Var2.c == ge4Var.c) {
                    h.l = null;
                }
                h.b.add(ge4Var);
                h.c();
                if (h.h) {
                    de4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                ie4 h2 = de4.h(str);
                h2.b();
                h2.l = ge4Var;
                h2.c();
                break;
        }
    }
}
