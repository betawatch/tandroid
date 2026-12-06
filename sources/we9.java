// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class we9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ve9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final ve9 b(int i) {
        SparseArray sparseArray = this.a;
        ve9 ve9Var = (ve9) sparseArray.get(i);
        if (ve9Var != null) {
            return ve9Var;
        }
        ve9 ve9Var2 = new ve9();
        sparseArray.put(i, ve9Var2);
        return ve9Var2;
    }
}
