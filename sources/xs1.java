// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xs1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bl9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ pl9 n;
    public final /* synthetic */ qh7 r;
    public final /* synthetic */ wx1 s;

    public xs1(wx1 wx1Var, boolean z, boolean z2, int i, boolean z3, bl9 bl9Var, float f, float f2, pl9 pl9Var, qh7 qh7Var) {
        this.s = wx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = bl9Var;
        this.f = f;
        this.h = f2;
        this.n = pl9Var;
        this.r = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        wx1 wx1Var = this.s;
        if (wx1Var.rd != null) {
            wx1Var.rd = null;
            if (this.b) {
                wx1Var.F6(new ws1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                wx1Var.F6(new bl1(this, this.r, (byte) 21));
            }
            wx1Var.S5(true);
        }
    }
}
