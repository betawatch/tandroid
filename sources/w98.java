// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w98 extends an9 {
    public pd7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override // an9
    public final boolean D(co9 co9Var) {
        if (co9Var.b() == 0) {
            return false;
        }
        return this.c.D(co9Var);
    }

    @Override // gn9
    public final int b() {
        pd7 pd7Var = this.c;
        int K = pd7Var.K();
        pd7Var.Q0 = K;
        return K + 1;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        if (i > 0) {
            this.c.t(co9Var, i - 1);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        if (i != -983904) {
            return this.c.x(viewGroup, i);
        }
        wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
        this.e = wbVar;
        return new lm9(wbVar);
    }
}
