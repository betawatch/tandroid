// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd5 implements ur4, fe, st7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le5 b;

    public /* synthetic */ yd5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        int i = hm.H0(t5dVar, false).d;
        le5 le5Var = this.b;
        le5Var.n0 = i;
        d91 d91Var = le5Var.G;
        if (d91Var != null) {
            d91Var.setPadding(0, 0, 0, i);
        }
        le5Var.l0();
        le5Var.j0();
        return t5d.b;
    }

    @Override // ur4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 1:
                le5Var.s0();
                break;
            default:
                le5Var.finishFragment();
                break;
        }
    }
}
