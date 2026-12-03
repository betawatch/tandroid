// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3b b;

    public /* synthetic */ y2b(a3b a3bVar, byte b) {
        this.a = b;
        this.b = a3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.b();
                break;
            case 1:
                a3bVar.a();
                break;
            default:
                u31 u31Var = a3bVar.d;
                c3b c3bVar = a3bVar.q;
                y2b y2bVar = a3bVar.p;
                u87 u87Var = a3bVar.b;
                if (!a3bVar.l) {
                    a3bVar.l = true;
                    u87Var.f((int) a3bVar.k, a3bVar.c(), true);
                    long j = c3bVar.g;
                    int i = c3bVar.a;
                    c3bVar.g = j + a3bVar.k;
                    es7.f(i).k(es7.z3, new Object[0]);
                    a3bVar.k = 0L;
                    es7.f(i).k(es7.o1, Long.valueOf(u87.B0(u87Var.k)), Integer.valueOf(u87Var.f1()), u87Var.k.reactions);
                }
                if (!a3bVar.m) {
                    a3bVar.m = true;
                    a3bVar.f.b = 5000L;
                    pl.r(y2bVar);
                    pl.f3(y2bVar, 5000L);
                    u31Var.k(true);
                    u31Var.w = y2bVar;
                }
                a3bVar.e.b.setText(a3bVar.d());
                break;
        }
    }
}
