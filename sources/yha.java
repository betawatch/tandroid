// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yha {
    public final xha[] a = new xha[ft8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final k55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public yha() {
        int i = 0;
        while (true) {
            xha[] xhaVarArr = this.a;
            if (i >= xhaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new k55();
                this.f = uv7.E1;
                this.i = 1.0f;
                ao7.o0.put(new wha(this), Boolean.TRUE);
                return;
            }
            xhaVarArr[i] = new xha();
            i++;
        }
    }

    public static boolean d(xha xhaVar) {
        Bitmap bitmap;
        return (!xhaVar.j || (bitmap = xhaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        k55 k55Var;
        int i2;
        xha i3 = i(i);
        boolean d = d(i3);
        k55 k55Var2 = i3.b;
        l55 l55Var = i3.c;
        l55 l55Var2 = i3.d;
        if (d) {
            b(i3);
            k55Var = k55Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            k55Var = l55Var;
        } else {
            l55Var2.a(hp2.k(i2, l55Var.b));
            k55Var = l55Var2;
        }
        k55Var.t(paint, f, f2, f3, f4, k55Var == k55Var2 ? i3.k * f5 : f5);
    }

    public final void b(xha xhaVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = xhaVar.i;
        Paint paint = xhaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i = xhaVar.l;
        int i2 = this.j;
        if (i == i2 && xhaVar.m == generationId && xhaVar.n != null) {
            return;
        }
        xhaVar.l = i2;
        xhaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = xhaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || xhaVar.n.getHeight() != max2) {
            xhaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            xhaVar.o = new Canvas(xhaVar.n);
            xhaVar.b.c(xhaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(uv7.d4);
        paint.setXfermode(this.d);
        Bitmap bitmap4 = this.h;
        Bitmap bitmap5 = (bitmap4 == null || bitmap4.isRecycled() || ((bitmap = this.h) != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE)) ? null : this.h;
        Rect rect2 = this.b;
        if (bitmap5 != null) {
            rect2.set(0, 0, bitmap5.getWidth(), bitmap5.getHeight());
            xhaVar.o.drawBitmap(bitmap5, rect2, rect, paint);
            paint.setXfermode(null);
            paint.setAlpha(Math.round(this.i * 255.0f));
        }
        rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        xhaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
        paint.setXfermode(null);
        int i3 = this.g;
        if (i3 == 0 || xhaVar == this.a[2]) {
            return;
        }
        xhaVar.o.drawColor(i3);
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = bm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        xha i3 = i(i);
        float[] array = colorMatrix != null ? colorMatrix.getArray() : null;
        i3.k = i2 / 255.0f;
        if (Arrays.equals(array, i3.a)) {
            return;
        }
        i3.a = array != null ? (float[]) array.clone() : null;
        i3.j = colorMatrix != null;
        i3.e.setColorFilter(colorMatrix != null ? new ColorMatrixColorFilter(colorMatrix) : null);
        i3.l = -1;
    }

    public final void g(int i, Bitmap bitmap, j55 j55Var) {
        xha i2 = i(i);
        i2.h = j55Var;
        k55 k55Var = i2.b;
        if (j55Var == null) {
            j55Var = k55.x;
        }
        k55Var.d = j55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, j55 j55Var) {
        for (int i : ft8.G(3)) {
            g(i, bitmap, j55Var);
        }
    }

    public final xha i(int i) {
        return this.a[ft8.F(i)];
    }
}
