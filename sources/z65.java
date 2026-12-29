// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class z65 implements d75 {
    public static final gn4 s = new gn4((byte) 26);
    public final Paint a;
    public final x65 b;
    public final ui2 c;
    public y65 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public z65() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new x65();
        this.c = new ui2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        x65 x65Var = this.b;
        Matrix matrix = x65Var.a;
        if (bitmap != null) {
            return x65Var.a(this.d, bitmap, this.h, this.n);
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
        ui2 ui2Var = this.c;
        ((Matrix) ui2Var.c).set(matrix);
        ui2Var.b++;
        this.d = ui2Var;
    }

    @Override // d75
    public final void g(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        w65 w65Var = ((paint.getShader() instanceof w65) && ((w65) paint.getShader()).a == this.f) ? (w65) paint.getShader() : new w65(this.f);
        Matrix matrix = w65Var.c;
        matrix.set(w65Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        w65Var.setLocalMatrix(matrix);
        paint.setShader(w65Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(sh4.f(f5, ex7.d4));
    }

    @Override // v65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled() || (bitmapShader = this.e) == null) {
            return;
        }
        bitmapShader.setLocalMatrix(a());
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
