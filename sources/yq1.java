// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ za9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ nb9 n;

    public /* synthetic */ yq1(zq1 zq1Var, int i, boolean z, za9 za9Var, float f, float f2, nb9 nb9Var, byte b) {
        this.a = b;
        this.b = zq1Var;
        this.c = i;
        this.d = z;
        this.e = za9Var;
        this.f = f;
        this.h = f2;
        this.n = nb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pl.f3(new yq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                bw1 bw1Var = this.b.s;
                hg0 L6 = bw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) bw1Var).currentAccount;
                    jb9.d(bw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    jb9.f();
                    break;
                }
                break;
        }
    }
}
