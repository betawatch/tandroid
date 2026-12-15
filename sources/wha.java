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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wha {
    public final vha[] a = new vha[dt8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final i55 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public wha() {
        int i = 0;
        while (true) {
            vha[] vhaVarArr = this.a;
            if (i >= vhaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new i55();
                this.f = sv7.E1;
                this.i = 1.0f;
                yn7.o0.put(new uha(this), Boolean.TRUE);
                return;
            }
            vhaVarArr[i] = new vha();
            i++;
        }
    }

    public static boolean d(vha vhaVar) {
        Bitmap bitmap;
        return (!vhaVar.j || (bitmap = vhaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        i55 i55Var;
        int i2;
        vha i3 = i(i);
        boolean d = d(i3);
        i55 i55Var2 = i3.b;
        j55 j55Var = i3.c;
        j55 j55Var2 = i3.d;
        if (d) {
            b(i3);
            i55Var = i55Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            i55Var = j55Var;
        } else {
            j55Var2.a(hp2.k(i2, j55Var.b));
            i55Var = j55Var2;
        }
        i55Var.t(paint, f, f2, f3, f4, i55Var == i55Var2 ? i3.k * f5 : f5);
    }

    public final void b(vha vhaVar) {
        Bitmap bitmap;
        Bitmap bitmap2 = vhaVar.i;
        Paint paint = vhaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i = vhaVar.l;
        int i2 = this.j;
        if (i == i2 && vhaVar.m == generationId && vhaVar.n != null) {
            return;
        }
        vhaVar.l = i2;
        vhaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = vhaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || vhaVar.n.getHeight() != max2) {
            vhaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            vhaVar.o = new Canvas(vhaVar.n);
            vhaVar.b.c(vhaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(sv7.d4);
        paint.setXfermode(this.d);
        Bitmap bitmap4 = this.h;
        Bitmap bitmap5 = (bitmap4 == null || bitmap4.isRecycled() || ((bitmap = this.h) != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE)) ? null : this.h;
        Rect rect2 = this.b;
        if (bitmap5 != null) {
            rect2.set(0, 0, bitmap5.getWidth(), bitmap5.getHeight());
            vhaVar.o.drawBitmap(bitmap5, rect2, rect, paint);
            paint.setXfermode(null);
            paint.setAlpha(Math.round(this.i * 255.0f));
        }
        rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        vhaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
        paint.setXfermode(null);
        int i3 = this.g;
        if (i3 == 0 || vhaVar == this.a[2]) {
            return;
        }
        vhaVar.o.drawColor(i3);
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
        vha i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, h55 h55Var) {
        vha i2 = i(i);
        i2.h = h55Var;
        i55 i55Var = i2.b;
        if (h55Var == null) {
            h55Var = i55.x;
        }
        i55Var.d = h55Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, h55 h55Var) {
        for (int i : dt8.G(3)) {
            g(i, bitmap, h55Var);
        }
    }

    public final vha i(int i) {
        return this.a[dt8.F(i)];
    }
}
