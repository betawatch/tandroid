// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vp implements TypeEvaluator {
    public mi8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        mi8[] mi8VarArr = (mi8[]) obj;
        mi8[] mi8VarArr2 = (mi8[]) obj2;
        if (!dkf.a(mi8VarArr, mi8VarArr2)) {
            wo6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!dkf.a(this.a, mi8VarArr)) {
            this.a = dkf.e(mi8VarArr);
        }
        int i = 0;
        while (true) {
            int length = mi8VarArr.length;
            mi8[] mi8VarArr3 = this.a;
            if (i >= length) {
                return mi8VarArr3;
            }
            mi8 mi8Var = mi8VarArr3[i];
            mi8 mi8Var2 = mi8VarArr[i];
            mi8 mi8Var3 = mi8VarArr2[i];
            mi8Var.getClass();
            mi8Var.a = mi8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = mi8Var2.b;
                if (i2 < fArr.length) {
                    mi8Var.b[i2] = (mi8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
