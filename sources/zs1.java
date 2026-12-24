// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zs1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bm9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ pm9 n;
    public final /* synthetic */ fi7 r;
    public final /* synthetic */ yx1 s;

    public zs1(yx1 yx1Var, boolean z, boolean z2, int i, boolean z3, bm9 bm9Var, float f, float f2, pm9 pm9Var, fi7 fi7Var) {
        this.s = yx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = bm9Var;
        this.f = f;
        this.h = f2;
        this.n = pm9Var;
        this.r = fi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        yx1 yx1Var = this.s;
        if (yx1Var.rd != null) {
            yx1Var.rd = null;
            if (this.b) {
                yx1Var.F6(new ys1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                yx1Var.F6(new dl1(this, this.r, (byte) 21));
            }
            yx1Var.S5(true);
        }
    }
}
