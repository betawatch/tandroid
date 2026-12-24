// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8b b;

    public /* synthetic */ w8b(y8b y8bVar, byte b) {
        this.a = b;
        this.b = y8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y8b y8bVar = this.b;
        switch (b) {
            case 0:
                y8bVar.b();
                break;
            case 1:
                y8bVar.a();
                break;
            default:
                b41 b41Var = y8bVar.d;
                a9b a9bVar = y8bVar.q;
                w8b w8bVar = y8bVar.p;
                fc7 fc7Var = y8bVar.b;
                if (!y8bVar.l) {
                    y8bVar.l = true;
                    fc7Var.f((int) y8bVar.k, y8bVar.c(), true);
                    long j = a9bVar.g;
                    int i = a9bVar.a;
                    a9bVar.g = j + y8bVar.k;
                    xw7.f(i).k(xw7.E3, new Object[0]);
                    y8bVar.k = 0L;
                    xw7.f(i).k(xw7.q1, Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()), fc7Var.k.reactions);
                }
                if (!y8bVar.m) {
                    y8bVar.m = true;
                    y8bVar.f.b = 5000L;
                    bm.r(w8bVar);
                    bm.h3(w8bVar, 5000L);
                    b41Var.k(true);
                    b41Var.w = w8bVar;
                }
                y8bVar.e.b.setText(y8bVar.d());
                break;
        }
    }
}
