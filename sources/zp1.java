// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ w79 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ k89 n;

    public /* synthetic */ zp1(aq1 aq1Var, int i, boolean z, w79 w79Var, float f, float f2, k89 k89Var, byte b) {
        this.a = b;
        this.b = aq1Var;
        this.c = i;
        this.d = z;
        this.e = w79Var;
        this.f = f;
        this.h = f2;
        this.n = k89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                hl.e3(new zp1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                cv1 cv1Var = this.b.s;
                jf0 K6 = cv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) cv1Var).currentAccount;
                    g89.d(cv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    g89.f();
                    break;
                }
                break;
        }
    }
}
