// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x71 {
    public long a;
    public int b;
    public long c;
    public final SparseArray d = new SparseArray();

    public x71(long j) {
        this.a = j;
    }

    public final void a(g81 g81Var, int i) {
        SparseArray sparseArray = this.d;
        y71 y71Var = (y71) sparseArray.get(i, null);
        if (y71Var == null) {
            y71Var = new y71();
            sparseArray.put(i, y71Var);
        }
        long j = g81Var.c;
        y71Var.a += j;
        this.c += j;
        this.b++;
        y71Var.b.add(g81Var);
    }

    public final void b(g81 g81Var) {
        y71 y71Var = (y71) this.d.get(g81Var.d, null);
        if (y71Var == null || !y71Var.b.remove(g81Var)) {
            return;
        }
        long j = y71Var.a;
        long j2 = g81Var.c;
        y71Var.a = j - j2;
        this.c -= j2;
        this.b--;
    }
}
