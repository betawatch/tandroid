// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bl9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ pl9 n;

    public /* synthetic */ ws1(xs1 xs1Var, int i, boolean z, bl9 bl9Var, float f, float f2, pl9 pl9Var, byte b) {
        this.a = b;
        this.b = xs1Var;
        this.c = i;
        this.d = z;
        this.e = bl9Var;
        this.f = f;
        this.h = f2;
        this.n = pl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cn.h3(new ws1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                wx1 wx1Var = this.b.s;
                di0 S6 = wx1Var.S6(this.c, true);
                if (this.d) {
                    i = ((e) wx1Var).currentAccount;
                    ll9.d(wx1Var, this.e, S6, null, this.f, this.h, this.n, i, 1);
                    ll9.f();
                    break;
                }
                break;
        }
    }
}
