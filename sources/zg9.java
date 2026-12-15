// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zg9 {
    public final SparseArray a = new SparseArray();
    public int b = 0;

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i >= sparseArray.size()) {
                return;
            }
            ((yg9) sparseArray.valueAt(i)).a.clear();
            i++;
        }
    }

    public final yg9 b(int i) {
        SparseArray sparseArray = this.a;
        yg9 yg9Var = (yg9) sparseArray.get(i);
        if (yg9Var != null) {
            return yg9Var;
        }
        yg9 yg9Var2 = new yg9();
        sparseArray.put(i, yg9Var2);
        return yg9Var2;
    }
}
