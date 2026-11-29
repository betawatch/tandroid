// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ x69 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ l79 n;
    public final /* synthetic */ s67 r;
    public final /* synthetic */ zv1 s;

    public yq1(zv1 zv1Var, boolean z, boolean z2, int i, boolean z3, x69 x69Var, float f, float f2, l79 l79Var, s67 s67Var) {
        this.s = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = x69Var;
        this.f = f;
        this.h = f2;
        this.n = l79Var;
        this.r = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        zv1 zv1Var = this.s;
        if (zv1Var.ad != null) {
            zv1Var.ad = null;
            if (this.b) {
                zv1Var.z6(new xq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                zv1Var.z6(new vj1(this, this.r, (byte) 21));
            }
            zv1Var.M5(true);
        }
    }
}
