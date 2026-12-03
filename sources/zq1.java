// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ fa9 n;
    public final /* synthetic */ t87 r;
    public final /* synthetic */ bw1 s;

    public zq1(bw1 bw1Var, boolean z, boolean z2, int i, boolean z3, r99 r99Var, float f, float f2, fa9 fa9Var, t87 t87Var) {
        this.s = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = r99Var;
        this.f = f;
        this.h = f2;
        this.n = fa9Var;
        this.r = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        bw1 bw1Var = this.s;
        if (bw1Var.bd != null) {
            bw1Var.bd = null;
            if (this.b) {
                bw1Var.z6(new yq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                bw1Var.z6(new kk1(this, this.r, (byte) 20));
            }
            bw1Var.M5(true);
        }
    }
}
