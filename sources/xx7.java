// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xx7 extends qa9 {
    public x37 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.b() == 0) {
            return false;
        }
        return this.c.D(ub9Var);
    }

    @Override // xa9
    public final int b() {
        x37 x37Var = this.c;
        int K = x37Var.K();
        x37Var.N0 = K;
        return K + 1;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (i > 0) {
            this.c.t(ub9Var, i - 1);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
        this.e = tbVar;
        return new ba9(tbVar);
    }
}
