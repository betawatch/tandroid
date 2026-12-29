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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class via {
    public final uia[] a = new uia[nu8.G(3).length];
    public final Rect b;
    public final Rect c;
    public final PorterDuffXfermode d;
    public final z65 e;
    public int f;
    public int g;
    public Bitmap h;
    public float i;
    public int j;

    public via() {
        int i = 0;
        while (true) {
            uia[] uiaVarArr = this.a;
            if (i >= uiaVarArr.length) {
                this.b = new Rect();
                this.c = new Rect();
                this.d = new PorterDuffXfermode(PorterDuff.Mode.SRC);
                this.e = new z65();
                this.f = ex7.E1;
                this.i = 1.0f;
                bp7.o0.put(new tia(this), Boolean.TRUE);
                return;
            }
            uiaVarArr[i] = new uia();
            i++;
        }
    }

    public static boolean d(uia uiaVar) {
        Bitmap bitmap;
        return (!uiaVar.j || (bitmap = uiaVar.i) == null || bitmap.isRecycled()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, Paint paint, float f, float f2, float f3, float f4, float f5) {
        z65 z65Var;
        int i2;
        uia i3 = i(i);
        boolean d = d(i3);
        z65 z65Var2 = i3.b;
        a75 a75Var = i3.c;
        a75 a75Var2 = i3.d;
        if (d) {
            b(i3);
            z65Var = z65Var2;
        } else if (i3 == this.a[2] || (i2 = this.g) == 0) {
            z65Var = a75Var;
        } else {
            a75Var2.a(so2.l(i2, a75Var.b));
            z65Var = a75Var2;
        }
        z65Var.g(paint, f, f2, f3, f4, z65Var == z65Var2 ? i3.k * f5 : f5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r2 != r6) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(uia uiaVar) {
        Bitmap bitmap;
        int i;
        Bitmap.Config config;
        Bitmap bitmap2 = uiaVar.i;
        Paint paint = uiaVar.e;
        int generationId = bitmap2.getGenerationId();
        int i2 = uiaVar.l;
        int i3 = this.j;
        if (i2 == i3 && uiaVar.m == generationId && uiaVar.n != null) {
            return;
        }
        uiaVar.l = i3;
        uiaVar.m = generationId;
        float min = Math.min(1.0f, this.f / Math.max(bitmap2.getWidth(), bitmap2.getHeight()));
        int max = Math.max(1, Math.round(bitmap2.getWidth() * min));
        int max2 = Math.max(1, Math.round(bitmap2.getHeight() * min));
        Bitmap bitmap3 = uiaVar.n;
        if (bitmap3 == null || bitmap3.getWidth() != max || uiaVar.n.getHeight() != max2) {
            uiaVar.n = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            uiaVar.o = new Canvas(uiaVar.n);
            uiaVar.b.b(uiaVar.n);
        }
        Rect rect = this.c;
        rect.set(0, 0, max, max2);
        paint.setAlpha(ex7.d4);
        paint.setXfermode(this.d);
        Bitmap bitmap4 = this.h;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            Bitmap bitmap5 = this.h;
            if (bitmap5 != null && Build.VERSION.SDK_INT >= 26) {
                Bitmap.Config config2 = bitmap5.getConfig();
                config = Bitmap.Config.HARDWARE;
            }
            bitmap = this.h;
            Rect rect2 = this.b;
            if (bitmap != null) {
                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                uiaVar.o.drawBitmap(bitmap, rect2, rect, paint);
                paint.setXfermode(null);
                paint.setAlpha(Math.round(this.i * 255.0f));
            }
            rect2.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            uiaVar.o.drawBitmap(bitmap2, rect2, rect, paint);
            paint.setXfermode(null);
            i = this.g;
            if (i != 0 || uiaVar == this.a[2]) {
            }
            uiaVar.o.drawColor(i);
            return;
        }
        bitmap = null;
        Rect rect22 = this.b;
        if (bitmap != null) {
        }
        rect22.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        uiaVar.o.drawBitmap(bitmap2, rect22, rect, paint);
        paint.setXfermode(null);
        i = this.g;
        if (i != 0) {
        }
    }

    public final Paint c(int i) {
        Paint paint = i(i).f;
        Point point = nm.q;
        a(i, paint, point.x, point.y, 0.0f, 0.0f, 1.0f);
        return paint;
    }

    public final boolean e() {
        return d(this.a[0]);
    }

    public final void f(int i, ColorMatrix colorMatrix, int i2) {
        uia i3 = i(i);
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

    public final void g(int i, Bitmap bitmap, y65 y65Var) {
        uia i2 = i(i);
        i2.h = y65Var;
        z65 z65Var = i2.b;
        if (y65Var == null) {
            y65Var = z65.s;
        }
        z65Var.d = y65Var;
        if (i2.g != bitmap) {
            i2.g = bitmap;
            if (bitmap != null && Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
            }
            i2.i = bitmap;
            i2.l = -1;
        }
    }

    public final void h(Bitmap bitmap, y65 y65Var) {
        for (int i : nu8.G(3)) {
            g(i, bitmap, y65Var);
        }
    }

    public final uia i(int i) {
        return this.a[nu8.F(i)];
    }
}
