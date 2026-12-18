// default package

import android.animation.TypeEvaluator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vo implements TypeEvaluator {
    public ah8[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        ah8[] ah8VarArr = (ah8[]) obj;
        ah8[] ah8VarArr2 = (ah8[]) obj2;
        if (!qhf.a(ah8VarArr, ah8VarArr2)) {
            nn6.k("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!qhf.a(this.a, ah8VarArr)) {
            this.a = qhf.e(ah8VarArr);
        }
        int i = 0;
        while (true) {
            int length = ah8VarArr.length;
            ah8[] ah8VarArr3 = this.a;
            if (i >= length) {
                return ah8VarArr3;
            }
            ah8 ah8Var = ah8VarArr3[i];
            ah8 ah8Var2 = ah8VarArr[i];
            ah8 ah8Var3 = ah8VarArr2[i];
            ah8Var.getClass();
            ah8Var.a = ah8Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = ah8Var2.b;
                if (i2 < fArr.length) {
                    ah8Var.b[i2] = (ah8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                }
            }
            i++;
        }
    }
}
