// default package

import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y3a implements st6 {
    public final float a;
    public final Matrix b;
    public Matrix c;

    public y3a(float f) {
        this.a = f;
        Matrix matrix = new Matrix();
        this.b = matrix;
        matrix.postScale(1.0f, 1.0f);
        matrix.postRotate(f);
    }

    @Override // st6
    public final Matrix a() {
        Matrix matrix = this.c;
        wyh.l(matrix, "configure must be called first");
        return matrix;
    }

    @Override // st6
    public final /* synthetic */ float[] b(long j) {
        return sh4.a(this, j);
    }

    @Override // st6
    public final int c() {
        return 9729;
    }

    @Override // f55
    public final boolean d(int i, int i2) {
        pwa e = e(i, i2);
        Matrix matrix = this.c;
        matrix.getClass();
        return matrix.isIdentity() && i == e.a && i2 == e.b;
    }

    @Override // st6
    public final pwa e(int i, int i2) {
        wyh.e("inputWidth must be positive", i > 0);
        wyh.e("inputHeight must be positive", i2 > 0);
        Matrix matrix = this.b;
        this.c = new Matrix(matrix);
        if (matrix.isIdentity()) {
            return new pwa(i, i2);
        }
        float f = i;
        float f2 = i2;
        float f3 = f / f2;
        this.c.preScale(f3, 1.0f);
        this.c.postScale(1.0f / f3, 1.0f);
        float[][] fArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}};
        float f4 = Float.MIN_VALUE;
        int i3 = 0;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        float f7 = Float.MIN_VALUE;
        while (true) {
            Matrix matrix2 = this.c;
            if (i3 >= 4) {
                float f8 = (f4 - f5) / 2.0f;
                float f9 = (f7 - f6) / 2.0f;
                matrix2.postScale(1.0f / f8, 1.0f / f9);
                return new pwa(Math.round(f * f8), Math.round(f2 * f9));
            }
            float[] fArr2 = fArr[i3];
            matrix2.mapPoints(fArr2);
            f5 = Math.min(f5, fArr2[0]);
            f4 = Math.max(f4, fArr2[0]);
            f6 = Math.min(f6, fArr2[1]);
            f7 = Math.max(f7, fArr2[1]);
            i3++;
        }
    }

    @Override // f55
    public final /* synthetic */ m55 f(Context context, boolean z) {
        return sh4.c(this, context, z);
    }

    @Override // qy3
    public final long g(long j) {
        return j;
    }
}
