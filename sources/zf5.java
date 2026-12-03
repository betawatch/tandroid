// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf5 implements kt4, md, lw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ zf5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // kt4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 1:
                mg5Var.s0();
                break;
            default:
                mg5Var.finishFragment();
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        int i = ol.I0(e9dVar, false).d;
        mg5 mg5Var = this.b;
        mg5Var.n0 = i;
        a91 a91Var = mg5Var.G;
        if (a91Var != null) {
            a91Var.setPadding(0, 0, 0, i);
        }
        mg5Var.l0();
        mg5Var.j0();
        return e9d.b;
    }
}
