// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x08 extends qb9 {
    public d57 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.b() == 0) {
            return false;
        }
        return this.c.D(rc9Var);
    }

    @Override // vb9
    public final int b() {
        d57 d57Var = this.c;
        int K = d57Var.K();
        d57Var.Q0 = K;
        return K + 1;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (i > 0) {
            this.c.t(rc9Var, i - 1);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 25, viewGroup.getContext(), this);
        this.e = wbVar;
        return new bb9(wbVar);
    }
}
