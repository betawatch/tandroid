// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xa5 {
    public ya5 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(ya5 ya5Var, Bitmap bitmap, float f, float f2) {
        long g = ya5Var.g();
        ya5 ya5Var2 = this.b;
        Matrix matrix = this.a;
        if (ya5Var2 == ya5Var && this.c == g && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = ya5Var;
        this.c = g;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        ya5Var.I(this.d, height, f, f2, matrix);
        return matrix;
    }
}
