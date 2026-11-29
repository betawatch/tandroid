// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ x69 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ l79 n;

    public /* synthetic */ xq1(yq1 yq1Var, int i, boolean z, x69 x69Var, float f, float f2, l79 l79Var, byte b) {
        this.a = b;
        this.b = yq1Var;
        this.c = i;
        this.d = z;
        this.e = x69Var;
        this.f = f;
        this.h = f2;
        this.n = l79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                hm.d3(new xq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                zv1 zv1Var = this.b.s;
                jg0 L6 = zv1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) zv1Var).currentAccount;
                    h79.d(zv1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    h79.f();
                    break;
                }
                break;
        }
    }
}
