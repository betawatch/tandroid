// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class za4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ jb4 c;

    public /* synthetic */ za4(String str, jb4 jb4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = jb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jb4 jb4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                lb4 h = gb4.h(str);
                h.b();
                jb4 jb4Var2 = h.l;
                if (jb4Var2 != null && jb4Var2.c == jb4Var.c) {
                    h.l = null;
                }
                h.b.add(jb4Var);
                h.c();
                if (h.h) {
                    gb4.e.cancelRunnable(h.d);
                    h.g = false;
                    h.h = false;
                }
                h.d(1000L);
                break;
            default:
                lb4 h2 = gb4.h(str);
                h2.b();
                h2.l = jb4Var;
                h2.c();
                break;
        }
    }
}
