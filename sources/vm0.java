// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ wm0 d;

    public vm0(wm0 wm0Var) {
        this.d = wm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        wm0 wm0Var = this.d;
        Paint paint = wm0Var.w;
        if (wm0Var.f == null) {
            wm0Var.f = new Bitmap[2];
            wm0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? wm0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = wm0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || wm0Var.f[i2].getWidth() != i) && (bitmap = wm0Var.f[i2]) != null)) {
                bitmap.recycle();
                wm0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wm0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    wm0Var.i[i2] = new Canvas(wm0Var.f[i2]);
                    wm0Var.i[i2].scale(i / wm0Var.e[i2].getWidth(), i3 / wm0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wm0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(j6c.u0(j6c.X5, wm0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(v18.d4);
            Utilities.stackBlurBitmap(wm0Var.e[i2], 15);
            Canvas canvas = wm0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(wm0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        cm.f3(new a00(this, (byte) 12));
    }
}
