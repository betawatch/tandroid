// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ym3 extends oa {
    public final boolean d;
    public final /* synthetic */ to3 e;

    public ym3(to3 to3Var, boolean z) {
        this.e = to3Var;
        this.d = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // zn9
    public final int b() {
        boolean z = this.d;
        to3 to3Var = this.e;
        return (z ? to3Var.H : to3Var.y).size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        bn3 bn3Var = (bn3) vo9Var.a;
        bn3Var.b = i;
        boolean z = this.d;
        to3 to3Var = this.e;
        if (z) {
            bn3Var.setDialogId(((zm3) to3Var.H.get(i)).c);
        } else {
            bn3Var.setDialogId(((zm3) to3Var.y.get(i)).c);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        bn3 bn3Var = new bn3(this.e, viewGroup.getContext());
        boolean z = this.d;
        bn3Var.R = z;
        if (z) {
            bn3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new en9(bn3Var);
    }
}
