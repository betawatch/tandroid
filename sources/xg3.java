// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xg3 extends la {
    public final boolean d;
    public final /* synthetic */ ui3 e;

    public xg3(ui3 ui3Var, boolean z) {
        this.e = ui3Var;
        this.d = z;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        boolean z = this.d;
        ui3 ui3Var = this.e;
        return (z ? ui3Var.E : ui3Var.y).size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        ah3 ah3Var = (ah3) ub9Var.a;
        ah3Var.b = i;
        boolean z = this.d;
        ui3 ui3Var = this.e;
        if (z) {
            ah3Var.setDialogId(((yg3) ui3Var.E.get(i)).c);
        } else {
            ah3Var.setDialogId(((yg3) ui3Var.y.get(i)).c);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ah3 ah3Var = new ah3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ah3Var.O = z;
        if (z) {
            ah3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ba9(ah3Var);
    }
}
