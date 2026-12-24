// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yf3 extends afc {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public yf3(zf3 zf3Var) {
        d(zf3Var);
        this.J = zf3Var.w0;
        this.K = zf3Var.x0;
        this.L = zf3Var.y0;
        this.M = zf3Var.z0;
        this.N = zf3Var.A0;
        this.O = zf3Var.B0;
        this.P = zf3Var.C0;
        SparseArray sparseArray = zf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = zf3Var.E0.clone();
    }

    @Override // afc
    public final void a(yec yecVar) {
        this.H.put(yecVar.a, yecVar);
    }

    @Override // afc
    public final bfc b() {
        return new zf3(this);
    }

    @Override // afc
    public final afc c() {
        super.c();
        return this;
    }

    public yf3() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}
