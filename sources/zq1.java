// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ s99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ga9 n;

    public /* synthetic */ zq1(ar1 ar1Var, int i, boolean z, s99 s99Var, float f, float f2, ga9 ga9Var, byte b) {
        this.a = b;
        this.b = ar1Var;
        this.c = i;
        this.d = z;
        this.e = s99Var;
        this.f = f;
        this.h = f2;
        this.n = ga9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pl.f3(new zq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                cw1 cw1Var = this.b.s;
                hg0 L6 = cw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) cw1Var).currentAccount;
                    ca9.d(cw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    ca9.f();
                    break;
                }
                break;
        }
    }
}
