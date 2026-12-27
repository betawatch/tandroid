// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class za5 implements db5 {
    public static final zq4 s = new zq4((byte) 27);
    public final Paint a;
    public final xa5 b;
    public final fl2 c;
    public ya5 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public za5() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new xa5();
        this.c = new fl2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        xa5 xa5Var = this.b;
        Matrix matrix = xa5Var.a;
        if (bitmap != null) {
            return xa5Var.a(this.d, bitmap, this.h, this.n);
        }
        matrix.reset();
        return matrix;
    }

    public final void b(Bitmap bitmap) {
        if (this.f != bitmap) {
            this.f = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.e = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
    }

    public final void c(Matrix matrix) {
        fl2 fl2Var = this.c;
        ((Matrix) fl2Var.c).set(matrix);
        fl2Var.b++;
        this.d = fl2Var;
    }

    @Override // db5
    public final void e(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        wa5 wa5Var = ((paint.getShader() instanceof wa5) && ((wa5) paint.getShader()).a == this.f) ? (wa5) paint.getShader() : new wa5(this.f);
        Matrix matrix = wa5Var.c;
        matrix.set(wa5Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        wa5Var.setLocalMatrix(matrix);
        paint.setShader(wa5Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(jl4.f(f5, q28.d4));
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled() || (bitmapShader = this.e) == null) {
            return;
        }
        bitmapShader.setLocalMatrix(a());
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
