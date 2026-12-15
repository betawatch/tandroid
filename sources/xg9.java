// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((wg9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final wg9 b(int i) {
        SparseArray sparseArray = this.a;
        wg9 wg9Var = (wg9) sparseArray.get(i);
        if (wg9Var != null) {
            return wg9Var;
        }
        wg9 wg9Var2 = new wg9();
        sparseArray.put(i, wg9Var2);
        return wg9Var2;
    }
}
