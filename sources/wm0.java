// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ xm0 d;

    public wm0(xm0 xm0Var) {
        this.d = xm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        xm0 xm0Var = this.d;
        Paint paint = xm0Var.w;
        if (xm0Var.f == null) {
            xm0Var.f = new Bitmap[2];
            xm0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? xm0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = xm0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || xm0Var.f[i2].getWidth() != i) && (bitmap = xm0Var.f[i2]) != null)) {
                bitmap.recycle();
                xm0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = xm0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    xm0Var.i[i2] = new Canvas(xm0Var.f[i2]);
                    xm0Var.i[i2].scale(i / xm0Var.e[i2].getWidth(), i3 / xm0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = xm0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(aje.u0(aje.X5, xm0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(yv7.d4);
            Utilities.stackBlurBitmap(xm0Var.e[i2], 15);
            Canvas canvas = xm0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(xm0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        nm.h3(new qz(this, (byte) 14));
    }
}
