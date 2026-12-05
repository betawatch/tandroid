// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ za9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ nb9 n;
    public final /* synthetic */ e97 r;
    public final /* synthetic */ bw1 s;

    public zq1(bw1 bw1Var, boolean z, boolean z2, int i, boolean z3, za9 za9Var, float f, float f2, nb9 nb9Var, e97 e97Var) {
        this.s = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = za9Var;
        this.f = f;
        this.h = f2;
        this.n = nb9Var;
        this.r = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        bw1 bw1Var = this.s;
        if (bw1Var.gd != null) {
            bw1Var.gd = null;
            if (this.b) {
                bw1Var.z6(new yq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                bw1Var.z6(new kk1(this, this.r, (byte) 20));
            }
            bw1Var.M5(true);
        }
    }
}
