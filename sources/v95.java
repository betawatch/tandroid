// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class v95 {
    public w95 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(w95 w95Var, Bitmap bitmap, float f, float f2) {
        long h = w95Var.h();
        w95 w95Var2 = this.b;
        Matrix matrix = this.a;
        if (w95Var2 == w95Var && this.c == h && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = w95Var;
        this.c = h;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        w95Var.A(this.d, height, f, f2, matrix);
        return matrix;
    }
}
