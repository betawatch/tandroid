// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ q99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ea9 n;
    public final /* synthetic */ s87 r;
    public final /* synthetic */ bw1 s;

    public zq1(bw1 bw1Var, boolean z, boolean z2, int i, boolean z3, q99 q99Var, float f, float f2, ea9 ea9Var, s87 s87Var) {
        this.s = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = q99Var;
        this.f = f;
        this.h = f2;
        this.n = ea9Var;
        this.r = s87Var;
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
