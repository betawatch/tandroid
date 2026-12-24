// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ xn0 d;

    public wn0(xn0 xn0Var) {
        this.d = xn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        xn0 xn0Var = this.d;
        Paint paint = xn0Var.w;
        if (xn0Var.f == null) {
            xn0Var.f = new Bitmap[2];
            xn0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? xn0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = xn0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || xn0Var.f[i2].getWidth() != i) && (bitmap = xn0Var.f[i2]) != null)) {
                bitmap.recycle();
                xn0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = xn0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    xn0Var.i[i2] = new Canvas(xn0Var.f[i2]);
                    xn0Var.i[i2].scale(i / xn0Var.e[i2].getWidth(), i3 / xn0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = xn0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(l8c.u0(l8c.X5, xn0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(j38.d4);
            Utilities.stackBlurBitmap(xn0Var.e[i2], 15);
            Canvas canvas = xn0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(xn0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        cn.g3(new h00(this, (byte) 14));
    }
}
