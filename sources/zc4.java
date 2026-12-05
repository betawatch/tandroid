// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ jd4 c;

    public /* synthetic */ zc4(String str, jd4 jd4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = jd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jd4 jd4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ld4 h = gd4.h(str);
                h.b();
                jd4 jd4Var2 = h.l;
                if (jd4Var2 != null && jd4Var2.c == jd4Var.c) {
                    h.l = null;
                }
                h.b.add(jd4Var);
                h.c();
                if (h.h) {
                    gd4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                ld4 h2 = gd4.h(str);
                h2.b();
                h2.l = jd4Var;
                h2.c();
                break;
        }
    }
}
