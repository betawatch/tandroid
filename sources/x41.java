// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x41 implements oa4 {
    public static final e31 s = new e31();
    public final ma4 a;
    public final int b;
    public final ur4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public jj2 f;
    public long h;
    public w6a n;
    public ur4[] r;

    public x41(ma4 ma4Var, int i, ur4 ur4Var) {
        this.a = ma4Var;
        this.b = i;
        this.c = ur4Var;
    }

    @Override // oa4
    public final void A() {
        SparseArray sparseArray = this.d;
        ur4[] ur4VarArr = new ur4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ur4 ur4Var = ((v41) sparseArray.valueAt(i)).d;
            ur4Var.getClass();
            ur4VarArr[i] = ur4Var;
        }
        this.r = ur4VarArr;
    }

    public final qj2 a() {
        w6a w6aVar = this.n;
        if (w6aVar instanceof qj2) {
            return (qj2) w6aVar;
        }
        if (w6aVar instanceof qr6) {
            return ((qr6) w6aVar).a;
        }
        return null;
    }

    public final void b(jj2 jj2Var, long j, long j2) {
        this.f = jj2Var;
        this.h = j2;
        boolean z = this.e;
        ma4 ma4Var = this.a;
        if (!z) {
            ma4Var.f(this);
            if (j != -9223372036854775807L) {
                ma4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        ma4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            v41 v41Var = (v41) sparseArray.valueAt(i);
            if (jj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j2;
                jac L = jj2Var.L(v41Var.a);
                v41Var.e = L;
                ur4 ur4Var = v41Var.d;
                if (ur4Var != null) {
                    L.g(ur4Var);
                }
            }
            i++;
        }
    }

    @Override // oa4
    public final jac m0(int i, int i2) {
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            p5f.p(this.r == null);
            v41Var = new v41(i, i2, i2 == this.b ? this.c : null);
            jj2 jj2Var = this.f;
            long j = this.h;
            if (jj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                jac L = jj2Var.L(i2);
                v41Var.e = L;
                ur4 ur4Var = v41Var.d;
                if (ur4Var != null) {
                    L.g(ur4Var);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override // oa4
    public final void x0(w6a w6aVar) {
        this.n = w6aVar;
    }
}
