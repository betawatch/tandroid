// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bm9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ pm9 n;

    public /* synthetic */ ys1(zs1 zs1Var, int i, boolean z, bm9 bm9Var, float f, float f2, pm9 pm9Var, byte b) {
        this.a = b;
        this.b = zs1Var;
        this.c = i;
        this.d = z;
        this.e = bm9Var;
        this.f = f;
        this.h = f2;
        this.n = pm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cn.h3(new ys1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                yx1 yx1Var = this.b.s;
                di0 S6 = yx1Var.S6(this.c, true);
                if (this.d) {
                    i = ((e) yx1Var).currentAccount;
                    lm9.d(yx1Var, this.e, S6, null, this.f, this.h, this.n, i, 1);
                    lm9.f();
                    break;
                }
                break;
        }
    }
}
