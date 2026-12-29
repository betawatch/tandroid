// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wj3 extends ma {
    public final boolean d;
    public final /* synthetic */ rl3 e;

    public wj3(rl3 rl3Var, boolean z) {
        this.e = rl3Var;
        this.d = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        boolean z = this.d;
        rl3 rl3Var = this.e;
        return (z ? rl3Var.H : rl3Var.y).size();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        zj3 zj3Var = (zj3) ci9Var.a;
        zj3Var.b = i;
        boolean z = this.d;
        rl3 rl3Var = this.e;
        if (z) {
            zj3Var.setDialogId(((xj3) rl3Var.H.get(i)).c);
        } else {
            zj3Var.setDialogId(((xj3) rl3Var.y.get(i)).c);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        zj3 zj3Var = new zj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        zj3Var.R = z;
        if (z) {
            zj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new mg9(zj3Var);
    }
}
