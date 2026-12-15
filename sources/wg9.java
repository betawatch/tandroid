// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((vg9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final vg9 b(int i) {
        SparseArray sparseArray = this.a;
        vg9 vg9Var = (vg9) sparseArray.get(i);
        if (vg9Var != null) {
            return vg9Var;
        }
        vg9 vg9Var2 = new vg9();
        sparseArray.put(i, vg9Var2);
        return vg9Var2;
    }
}
