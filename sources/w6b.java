// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6b b;

    public /* synthetic */ w6b(y6b y6bVar, byte b) {
        this.a = b;
        this.b = y6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y6b y6bVar = this.b;
        switch (b) {
            case 0:
                y6bVar.b();
                break;
            case 1:
                y6bVar.a();
                break;
            default:
                e41 e41Var = y6bVar.d;
                a7b a7bVar = y6bVar.q;
                w6b w6bVar = y6bVar.p;
                xa7 xa7Var = y6bVar.b;
                if (!y6bVar.l) {
                    y6bVar.l = true;
                    xa7Var.f((int) y6bVar.k, y6bVar.c(), true);
                    long j = a7bVar.g;
                    int i = a7bVar.a;
                    a7bVar.g = j + y6bVar.k;
                    ov7.f(i).k(ov7.B3, new Object[0]);
                    y6bVar.k = 0L;
                    ov7.f(i).k(ov7.q1, Long.valueOf(xa7.B0(xa7Var.k)), Integer.valueOf(xa7Var.f1()), xa7Var.k.reactions);
                }
                if (!y6bVar.m) {
                    y6bVar.m = true;
                    y6bVar.f.b = 5000L;
                    bm.r(w6bVar);
                    bm.g3(w6bVar, 5000L);
                    e41Var.k(true);
                    e41Var.w = w6bVar;
                }
                y6bVar.e.b.setText(y6bVar.d());
                break;
        }
    }
}
