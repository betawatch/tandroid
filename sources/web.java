// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class web implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yeb b;

    public /* synthetic */ web(yeb yebVar, byte b) {
        this.a = b;
        this.b = yebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yeb yebVar = this.b;
        switch (b) {
            case 0:
                yebVar.b();
                break;
            case 1:
                yebVar.a();
                break;
            default:
                w41 w41Var = yebVar.d;
                afb afbVar = yebVar.q;
                web webVar = yebVar.p;
                ug7 ug7Var = yebVar.b;
                if (!yebVar.l) {
                    yebVar.l = true;
                    ug7Var.f((int) yebVar.k, yebVar.c(), true);
                    long j = afbVar.g;
                    int i = afbVar.a;
                    afbVar.g = j + yebVar.k;
                    v18.f(i).k(v18.B3, new Object[0]);
                    yebVar.k = 0L;
                    v18.f(i).k(v18.q1, Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(ug7Var.f1()), ug7Var.k.reactions);
                }
                if (!yebVar.m) {
                    yebVar.m = true;
                    yebVar.f.b = 5000L;
                    cm.r(webVar);
                    cm.g3(webVar, 5000L);
                    w41Var.k(true);
                    w41Var.w = webVar;
                }
                yebVar.e.b.setText(yebVar.d());
                break;
        }
    }
}
