// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y89 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final tfh p;
    public final s95 a;
    public final r95 b;
    public final go0 c;
    public final go0 d;
    public final go0 e;
    public final bb5 f;
    public final go0 g;
    public final cp9 h = new cp9(0, false);
    public final cp9 i = new cp9(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, 0.65f);
        an.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new tfh((byte) 24);
    }

    public y89(da5 da5Var, wi0 wi0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            wi0Var.m = true;
            s95 s95Var = wi0Var.h;
            this.a = s95Var;
            this.b = s95Var != null ? s95Var.d(4) : null;
        } else {
            this.a = null;
            this.b = null;
        }
        va5 x89Var = new x89(this, null);
        va5 x89Var2 = new x89(this, new w89(wi0Var.c));
        this.c = a(da5Var, x89Var);
        go0 a = a(da5Var, x89Var2);
        this.d = a;
        a.k = true;
        bb5 bb5Var = new bb5(x89Var2, new w89(wi0Var.g));
        this.f = bb5Var;
        go0 a2 = a(da5Var, bb5Var);
        this.e = a2;
        a2.k = true;
        this.g = a(da5Var, new w89(wi0Var.c));
    }

    public final go0 a(da5 da5Var, va5 va5Var) {
        go0 go0Var = new go0(va5Var, va5Var, va5Var);
        go0Var.j = da5Var;
        go0Var.g = this.h;
        go0Var.f = this.i;
        return go0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((eo0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        s95 s95Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (s95Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = an.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (s95Var.k != colorMatrixColorFilter) {
                    s95Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < s95Var.b; i2++) {
                        ((q95) s95Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
