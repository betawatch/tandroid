// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ fa9 n;

    public /* synthetic */ yq1(zq1 zq1Var, int i, boolean z, r99 r99Var, float f, float f2, fa9 fa9Var, byte b) {
        this.a = b;
        this.b = zq1Var;
        this.c = i;
        this.d = z;
        this.e = r99Var;
        this.f = f;
        this.h = f2;
        this.n = fa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ol.e3(new yq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                bw1 bw1Var = this.b.s;
                gg0 L6 = bw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) bw1Var).currentAccount;
                    ba9.d(bw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    ba9.f();
                    break;
                }
                break;
        }
    }
}
