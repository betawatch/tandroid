// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vi3 extends oa {
    public final boolean d;
    public final /* synthetic */ qk3 e;

    public vi3(qk3 qk3Var, boolean z) {
        this.e = qk3Var;
        this.d = z;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // mf9
    public final int b() {
        boolean z = this.d;
        qk3 qk3Var = this.e;
        return (z ? qk3Var.E : qk3Var.y).size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        yi3 yi3Var = (yi3) ig9Var.a;
        yi3Var.b = i;
        boolean z = this.d;
        qk3 qk3Var = this.e;
        if (z) {
            yi3Var.setDialogId(((wi3) qk3Var.E.get(i)).c);
        } else {
            yi3Var.setDialogId(((wi3) qk3Var.y.get(i)).c);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        yi3 yi3Var = new yi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yi3Var.O = z;
        if (z) {
            yi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new re9(yi3Var);
    }
}
