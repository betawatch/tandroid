// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x41 implements eb4 {
    public static final e31 s = new e31();
    public final cb4 a;
    public final int b;
    public final is4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public vj2 f;
    public long h;
    public y7a n;
    public is4[] r;

    public x41(cb4 cb4Var, int i, is4 is4Var) {
        this.a = cb4Var;
        this.b = i;
        this.c = is4Var;
    }

    @Override // eb4
    public final void C() {
        SparseArray sparseArray = this.d;
        is4[] is4VarArr = new is4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            is4 is4Var = ((v41) sparseArray.valueAt(i)).d;
            is4Var.getClass();
            is4VarArr[i] = is4Var;
        }
        this.r = is4VarArr;
    }

    public final ck2 a() {
        y7a y7aVar = this.n;
        if (y7aVar instanceof ck2) {
            return (ck2) y7aVar;
        }
        if (y7aVar instanceof ms6) {
            return ((ms6) y7aVar).a;
        }
        return null;
    }

    public final void b(vj2 vj2Var, long j, long j2) {
        this.f = vj2Var;
        this.h = j2;
        boolean z = this.e;
        cb4 cb4Var = this.a;
        if (!z) {
            cb4Var.f(this);
            if (j != -9223372036854775807L) {
                cb4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        cb4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            v41 v41Var = (v41) sparseArray.valueAt(i);
            if (vj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j2;
                fcc P = vj2Var.P(v41Var.a);
                v41Var.e = P;
                is4 is4Var = v41Var.d;
                if (is4Var != null) {
                    P.g(is4Var);
                }
            }
            i++;
        }
    }

    @Override // eb4
    public final fcc m0(int i, int i2) {
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            m7f.p(this.r == null);
            v41Var = new v41(i, i2, i2 == this.b ? this.c : null);
            vj2 vj2Var = this.f;
            long j = this.h;
            if (vj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                fcc P = vj2Var.P(i2);
                v41Var.e = P;
                is4 is4Var = v41Var.d;
                if (is4Var != null) {
                    P.g(is4Var);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override // eb4
    public final void w0(y7a y7aVar) {
        this.n = y7aVar;
    }
}
