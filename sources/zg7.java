// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zg7 {
    public final SparseArray a;
    public iy3 b;

    public zg7(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(iy3 iy3Var, int i, int i2) {
        int a = iy3Var.a(i);
        SparseArray sparseArray = this.a;
        zg7 zg7Var = (zg7) sparseArray.get(a);
        if (zg7Var == null) {
            zg7Var = new zg7(1);
            sparseArray.put(iy3Var.a(i), zg7Var);
        }
        if (i2 > i) {
            zg7Var.a(iy3Var, i + 1, i2);
        } else {
            zg7Var.b = iy3Var;
        }
    }
}
