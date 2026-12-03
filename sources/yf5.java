// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf5 implements jt4, md, kw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;

    public /* synthetic */ yf5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override // jt4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 1:
                lg5Var.s0();
                break;
            default:
                lg5Var.finishFragment();
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        int i = ol.I0(d9dVar, false).d;
        lg5 lg5Var = this.b;
        lg5Var.n0 = i;
        a91 a91Var = lg5Var.G;
        if (a91Var != null) {
            a91Var.setPadding(0, 0, 0, i);
        }
        lg5Var.l0();
        lg5Var.j0();
        return d9d.b;
    }
}
