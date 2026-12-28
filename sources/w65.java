// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class w65 {
    public x65 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(x65 x65Var, Bitmap bitmap, float f, float f2) {
        long B = x65Var.B();
        x65 x65Var2 = this.b;
        Matrix matrix = this.a;
        if (x65Var2 == x65Var && this.c == B && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = x65Var;
        this.c = B;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        x65Var.W(this.d, height, f, f2, matrix);
        return matrix;
    }
}
